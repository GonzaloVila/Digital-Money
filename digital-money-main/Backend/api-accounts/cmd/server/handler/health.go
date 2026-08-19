package handler

import (
	"net/http"

	"github.com/digital-money/Backend/api-accounts/pkg/web/response"
	"github.com/gin-gonic/gin"
)


type Health struct {}

func NewHealth() *Health {
	return &Health{}
}

func (h *Health) HealthCheck() gin.HandlerFunc {
	return func (ctx *gin.Context)  {
		response.WebResponse(ctx, http.StatusOK, "API-ACCOUNTS is working and healthy", nil)
	}
}

func (h * Health) HealthStatus() gin.HandlerFunc {
	return func (ctx *gin.Context) {
		response.WebResponse(ctx, http.StatusOK, "API-ACCOUNTS is up", nil)
	}
}