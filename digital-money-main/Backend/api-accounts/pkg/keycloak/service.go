package keycloak

import (
	"context"
	"crypto/tls"
	"fmt"
	"net/http"
	"strings"
	"time"

	"github.com/coreos/go-oidc"
	"github.com/digital-money/Backend/api-accounts/pkg/utils"
	"github.com/digital-money/Backend/api-accounts/pkg/web/response"
	"github.com/gin-gonic/gin"
)

var (
	REALM            = ""
	REALM_CONFIG_URL = ""
	CLIENT_ID        = ""
	CLIENT_SECRET    = ""
)

func SetUp(realm string, realmUrl string, clientId string, clientSecret string) {
	REALM = realm
	REALM_CONFIG_URL = realmUrl
	CLIENT_ID = clientId
	CLIENT_SECRET = clientSecret
}

func IsAuthorizedJWT(roles ...string) gin.HandlerFunc {
	return func(ctxGin *gin.Context) {
		token := ctxGin.GetHeader("Authorization")
		if len(token) <= 7 {
			response.WebResponseAbort(ctxGin, http.StatusForbidden, nil, fmt.Errorf("Forbidden access"))
			return
		}
		rawAccesssToken := strings.Replace(token, "Bearer ", "", 1)
		tr := &http.Transport{
			TLSClientConfig: &tls.Config{InsecureSkipVerify: true},
		}
		client := &http.Client{
			Timeout:   time.Duration(6000) * time.Second,
			Transport: tr,
		}
		ctx := oidc.ClientContext(context.Background(), client)
		provider, err := oidc.NewProvider(ctx, REALM_CONFIG_URL)
		if err != nil {
			response.WebResponseAbort(ctxGin, http.StatusInternalServerError, nil, err)
			return
		}
		oidcConfig := &oidc.Config{
			ClientID: CLIENT_ID,
		}
		verifier := provider.Verifier(oidcConfig)
		idToken, err := verifier.Verify(ctx, rawAccesssToken)
		if err != nil {
			response.WebResponseAbort(ctxGin, http.StatusUnauthorized, nil, fmt.Errorf("Unauthorized access"))
			return
		}
		var IDTokenClaims Claims
		if err := idToken.Claims(&IDTokenClaims); err != nil {
			return
		}
		userAccessRoles := IDTokenClaims.ResourceAccess.Gateway.Roles
		if len(roles) == 0 {
			ctxGin.Set("SecurityContext", &IDTokenClaims)
			ctxGin.Next()
			return
		}
		for _, rol := range userAccessRoles {
			if utils.InSliceStr(rol, roles) {
				ctxGin.Set("SecurityContext", &IDTokenClaims)
				ctxGin.Next()
				return
			}
		}
		// Si no tienes el rol, no se le concede el acceso
		response.WebResponseAbort(ctxGin, http.StatusForbidden, nil, fmt.Errorf("Forbidden access"))
	}
}
