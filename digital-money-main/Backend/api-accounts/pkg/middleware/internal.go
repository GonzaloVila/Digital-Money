package middleware

import (
	"errors"
	"net/http"

	"github.com/digital-money/Backend/api-accounts/pkg/web/response"
	"github.com/gin-gonic/gin"
)

func Internal() gin.HandlerFunc {
	return func(ctx *gin.Context) {
		seskatoken := LoadEnvVar("SESKA_TOKEN", "jhaodfowekkglfvsjlasd8342kdljaf0291209kfnaknowieur109023")
		seskaTokenHeader := ctx.Request.Header.Get("seska-token")
		if seskatoken != seskaTokenHeader {
			response.WebResponseAbort(ctx, http.StatusUnauthorized, nil, errors.New("unauthorized access"))
			return
		}
		ctx.Next()
	}
}