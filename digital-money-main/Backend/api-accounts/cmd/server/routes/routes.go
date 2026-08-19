package routes

import (
	"database/sql"

	"github.com/digital-money/Backend/api-accounts/cmd/server/handler"

	//"github.com/digital-money/Backend/api-accounts/docs"
	"github.com/digital-money/Backend/api-accounts/internal/account"
	"github.com/digital-money/Backend/api-accounts/internal/alias"
	"github.com/digital-money/Backend/api-accounts/pkg/middleware"
	"github.com/gin-gonic/gin"
	//ginSwagger "github.com/swaggo/gin-swagger"
	//"github.com/swaggo/gin-swagger/swaggerFiles"
)

type Router interface {
	MapRoutes()
}

type path struct {
	public     *gin.RouterGroup
	private    *gin.RouterGroup
	authorized *gin.RouterGroup
}

type router struct {
	r        *gin.Engine
	db       *sql.DB
	health   *gin.RouterGroup
	accounts path
}

func (r *router) MapRoutes() {
	r.SetGroups()
	r.SetMiddlewares()
	r.buildHealthRoutes()
	r.buildAccountRoutes()
}

func (r *router) SetGroups() {
	r.health = r.r.Group("/accounts")
	r.accounts.authorized = r.r.Group("/accounts")
	r.accounts.private = r.r.Group("/accounts")
}

func (r *router) SetMiddlewares() {
	r.accounts.authorized.Use(middleware.Auth())
	r.accounts.private.Use(middleware.Internal())
}

func (r *router) buildHealthRoutes() {
	handler := handler.NewHealth()
	r.health.GET("/health", handler.HealthCheck())
	r.health.GET("/status", handler.HealthStatus())
}

func (r *router) buildAccountRoutes() {

	repoAlias := alias.NewRepository(r.db)
	serviceAlias := alias.NewService(repoAlias)

	repoAccount := account.NewRepository(r.db)
	serviceAccount := account.NewService(repoAccount, serviceAlias)
	handlerAccount := handler.NewAccount(serviceAccount)

	// GinSwagger
	//docs.SwaggerInfo.Host = os.Getenv("HOST")
	//r.accounts.GET("/docs/*any", ginSwagger.WrapHandler(swaggerFiles.Handler))

	r.accounts.authorized.POST("/id", handlerAccount.GetAccountUserByID())
	r.accounts.authorized.POST(("/cvu"), handlerAccount.GetAccountUserByCVU())
	r.accounts.authorized.POST("/user", handlerAccount.GetAccountByUser())
	r.accounts.authorized.POST("/create", handlerAccount.Create())
	r.accounts.authorized.PUT("/alias", handlerAccount.UpdateAlias())
	r.accounts.private.PUT("/balance", handlerAccount.UpdateBalance())
	r.accounts.private.POST("/active", handlerAccount.ActiveAccount())
}

func NewRouter(r *gin.Engine, db *sql.DB) Router {
	return &router{
		r:  r,
		db: db,
	}
}
