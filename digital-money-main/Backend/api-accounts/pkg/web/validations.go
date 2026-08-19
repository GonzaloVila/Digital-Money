package web

import (
	"errors"
	"net/http"
	"strconv"
	"strings"

	"github.com/digital-money/Backend/api-accounts/pkg/keycloak"
	"github.com/digital-money/Backend/api-accounts/pkg/web/response"
	"github.com/gin-gonic/gin"
)

func ValidateIntegerParam(value string, ctx *gin.Context) (int64, error) {
	number, err := strconv.Atoi(value)
	if err != nil {
		ctx.JSON(http.StatusBadRequest, response.NewReponse(http.StatusBadRequest, nil, errors.New("param must be an integer")))
		return 0, err
	}
	return int64(number), nil
}

func ValidateInteger(value string, ctx *gin.Context, msg string) (int64, error) {
	number, err := strconv.Atoi(value)
	if err != nil {
		ctx.JSON(http.StatusBadRequest, response.NewReponse(http.StatusBadRequest, nil, errors.New(msg)))
		return 0, err
	}
	return int64(number), nil
}

func ValidateFloat64Param(value string, ctx *gin.Context) (float64, error) {
	number, err := strconv.ParseFloat(value, 64)
	if err != nil {
		ctx.JSON(http.StatusBadRequest, response.NewReponse(http.StatusBadRequest, nil, errors.New("param must be a float")))
		return 0.0, err
	}
	return number, nil
}

func ValidateAlias(value string, ctx *gin.Context) error {
	values := strings.Split(value, ".")
	if len(values) != 3 {
		err := errors.New("alias format must be word1.word2.word3")
		ctx.JSON(http.StatusBadRequest, response.NewReponse(http.StatusBadRequest, nil, err))
		return err
	}
	return nil
}

func GetClaims(ctx *gin.Context) (*keycloak.Claims, error) {
	securityContextMap, ok := ctx.Get("SecurityContext")
	if !ok {
		err := errors.New("unauthorized access")
		response.WebResponse(ctx, 401, nil, err)
		return &keycloak.Claims{}, err
	}
	securityContext := securityContextMap.(*keycloak.Claims)
	return securityContext, nil
}

func GetUserID(ctx *gin.Context) (string, error) {
	securityContext, err := GetClaims(ctx)
	if err != nil {
		return "", err
	}
	return securityContext.UserID, nil
}
