package middleware

import (
	"github.com/digital-money/Backend/api-accounts/pkg/keycloak"
	"github.com/gin-gonic/gin"
)

func Auth(roles... string) gin.HandlerFunc {
	return keycloak.IsAuthorizedJWT(roles...)
}