package handler

import (
	"net/http"

	"github.com/digital-money/Backend/api-accounts/internal/account"
	"github.com/digital-money/Backend/api-accounts/pkg/web"
	"github.com/digital-money/Backend/api-accounts/pkg/web/errs"
	"github.com/digital-money/Backend/api-accounts/pkg/web/response"
	"github.com/gin-gonic/gin"
)

// ================================================================================================================================================

// Data Transfer Objects

type AccountUserReq struct {
	Value string `form:"value" binding:"required"`
}

type AccountAliasReq struct {
	AccountID int64  `form:"account_id" binding:"required"`
	Alias     string `form:"alias" binding:"required"`
}

type AccountBalanceReq struct {
	UserID     *string  `form:"user_id" binding:"required"`
	AccountCVU *string  `form:"account_cvu" binding:"required"`
	Amount     *float64 `form:"amount" binding:"required"`
}

// ================================================================================================================================================

type Account struct {
	accountService account.Service
}

func NewAccount(a account.Service) *Account {
	return &Account{
		accountService: a,
	}
}

func (a *Account) HealthCheck() gin.HandlerFunc {
	return func(ctx *gin.Context) {
		response.WebResponse(ctx, http.StatusOK, "API-ACCOUNTS /accounts is working and healthy", nil)
	}
}

// GetAccountUserByID godoc
// @Summary Post Account
// @Tags Accounts
// @Description post for account by id
// @Accept x-www-form-url-encoded
// @Produce json
// @Success 200 {object} response.Response
// @Failure 404 {object} response.Response
// @Router /accounts/id [post]
func (a *Account) GetAccountUserByID() gin.HandlerFunc {
	return func(c *gin.Context) {

		userID, err := web.GetUserID(c)
		if err != nil {
			return
		}

		var accReq AccountUserReq
		if !web.FormToStruct(c, &accReq, accReq) {
			return
		}

		accountID, err := web.ValidateInteger(accReq.Value, c, "value must be type of integer")
		if err != nil {
			return
		}

		account, err := a.accountService.GetAccountByIDAndUserID(c, userID, accountID)
		if err != nil {
			response.WebResponse(c, err.(*errs.Error).Code, nil, err)
			return
		}
		response.WebResponse(c, http.StatusOK, account, nil)
	}
}

// GetAccountUserByCVU godoc
// @Summary Post Account
// @Tags Accounts
// @Description post for account by cvu
// @Accept x-www-form-url-encoded
// @Produce json
// @Success 200 {object} response.Response
// @Failure 404 {object} response.Response
// @Router /accounts/cvu [post]
func (a *Account) GetAccountUserByCVU() gin.HandlerFunc {
	return func(c *gin.Context) {

		userID, err := web.GetUserID(c)
		if err != nil {
			return
		}

		var accReq AccountUserReq
		if !web.FormToStruct(c, &accReq, accReq) {
			return
		}

		account, err := a.accountService.GetAccountByCVUAndUserID(c, userID, accReq.Value)
		if err != nil {
			response.WebResponse(c, err.(*errs.Error).Code, nil, err)
			return
		}
		response.WebResponse(c, http.StatusOK, account, nil)
	}
}

// GetAccountByUser godoc
// @Summary Post Account
// @Tags Accounts
// @Description post account by user id
// @Accept x-www-form-url-encoded
// @Produce json
// @Success 200 {object} response.Response
// @Failure 404 {object} response.Response
// @Router /accounts/user [post]
func (a *Account) GetAccountByUser() gin.HandlerFunc {
	return func(c *gin.Context) {

		userID, err := web.GetUserID(c)
		if err != nil {
			return
		}

		account, err := a.accountService.GetAccountByUser(c, userID)
		if err != nil {
			response.WebResponse(c, err.(*errs.Error).Code, nil, err)
			return
		}
		response.WebResponse(c, http.StatusOK, account, nil)
	}
}

// Create godoc
// @Summary Create Account
// @Tags Accounts
// @Description create new account
// @Accept  json
// @Produce  json
// @Param employee body AccountReqStrict true "Account to store"
// @Success 201 {object} web.response
// @Failure 422 {object} web.errorResponse
// @Failure 500 {object} web.errorResponse
// @Router /accounts/create [post]
func (a *Account) Create() gin.HandlerFunc {
	return func(c *gin.Context) {

		userID, err := web.GetUserID(c)
		if err != nil {
			return
		}

		acc, err := a.accountService.Create(c, userID)

		if err != nil {
			response.WebResponse(c, err.(*errs.Error).Code, nil, err)
			return
		}

		response.WebResponse(c, http.StatusOK, acc, nil)
	}
}

// UpdateAlias godoc
// @Summary Update Alias
// @Tags Account
// @Description update account alias
// @Accept  json
// @Produce  json
// @Param employee body AccountAliasReq true "Alias to update"
// @Param account-id path int true "Account ID"
// @Success 200 {object} web.response
// @Failure 404 {object} web.errorResponse
// @Router /accounts/alias [patch]
func (a *Account) UpdateAlias() gin.HandlerFunc {
	return func(c *gin.Context) {

		userID, err := web.GetUserID(c)
		if err != nil {
			return
		}

		var accReq AccountAliasReq
		if !web.FormToStruct(c, &accReq, accReq) {
			return
		}

		if err = web.ValidateAlias(accReq.Alias, c); err != nil {
			return
		}

		newAlias, err := a.accountService.UpdateAlias(c, accReq.Alias, userID, accReq.AccountID)

		if err != nil {
			response.WebResponse(c, err.(*errs.Error).Code, nil, err)
			return
		}

		response.WebResponse(c, http.StatusOK, newAlias, nil)
	}
}

// UpdateBalance godoc
// @Summary Update Balance Amount
// @Tags Account
// @Description update account abalance amount
// @Accept x-www-form-urlencoded
// @Produce json
// @Param employee body AccountBalanceRe true "Balacen amount to update"
// @Success 200 {object} web.response
// @Failure 404 {object} web.errorResponse
// @Router /accounts/balance [patch]
func (a *Account) UpdateBalance() gin.HandlerFunc {
	return func(c *gin.Context) {

		var accReq AccountBalanceReq
		if !web.FormToStruct(c, &accReq, accReq) {
			return
		}

		accountBalance, err := a.accountService.UpdateBalanceByCVUAndUserID(c, *accReq.Amount, *accReq.UserID, *accReq.AccountCVU)

		if err != nil {
			response.WebResponse(c, err.(*errs.Error).Code, nil, err)
			return
		}

		response.WebResponse(c, http.StatusOK, accountBalance, nil)
	}
}


// ActiveAccount godoc
// @Summary Active Account
// @Tags Account
// @Description update to active account
// @Accept x-www-form-urlencoded
// @Produce json
// @Success 200 {object} web.response
// @Failure 404 {object} web.errorResponse
// @Router /accounts/active [patch]
func (a *Account) ActiveAccount() gin.HandlerFunc {
	return func(ctx *gin.Context) {

		var accReq AccountUserReq
		if !web.FormToStruct(ctx, &accReq, accReq) {
			return
		}

		err := a.accountService.ActiveAccount(ctx, accReq.Value)
		if err != nil {
			response.WebResponse(ctx, err.(*errs.Error).Code, nil, err)
			return
		}

		response.WebResponse(ctx, http.StatusOK, "account was activated", nil)

	}
}
