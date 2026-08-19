package middleware

import (
	"os"
	"strings"
	"fmt"
	"github.com/digital-money/Backend/api-accounts/pkg/logs"
)

var logger = logs.NewLog("MIDDLEWARE")

func LoadEnvVar(name string, setDefault string) string {
	envVar, ok := os.LookupEnv(name)
	if !ok {
		envVar = setDefault
	}
	logger.Info(fmt.Sprintf("Variable de entorno <%s> con valor %s", name, envVar))
	return strings.ToLower(envVar)
}