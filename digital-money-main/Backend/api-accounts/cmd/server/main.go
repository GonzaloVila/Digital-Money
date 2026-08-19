package main

import (
	"database/sql"
	"fmt"
	"os"
	"strings"

	"github.com/digital-money/Backend/api-accounts/cmd/server/routes"
	"github.com/digital-money/Backend/api-accounts/pkg/config"
	"github.com/digital-money/Backend/api-accounts/pkg/eureka"
	"github.com/digital-money/Backend/api-accounts/pkg/keycloak"
	"github.com/digital-money/Backend/api-accounts/pkg/logs"
	"github.com/gin-gonic/gin"
	"github.com/gin-contrib/cors"
	_ "github.com/go-sql-driver/mysql"
)

var logger = logs.NewLog("MAIN")

// @title DH-Money - Wallet
// @version 1.0
// @description This API Handles a virtual wallet.
func main() {

	configData := setUpConfigApplication()

	db, err := sql.Open("mysql", config.GetString(configData["datasource.url"]))
	if err != nil {
		panic(err)
	}

	r := gin.Default()
	r.Use(cors.Default())
	router := routes.NewRouter(r, db)
	router.MapRoutes()

	go eureka.LiveApp()

	port := fmt.Sprintf(":%d", config.GetInteger(configData["server.port"]))
	if err := r.Run(port); err != nil {
		eureka.DownApp()
		panic(err)
	}
}

func loadEnvVar(name string) string {
	envVar, ok := os.LookupEnv(name)
	if !ok {
		envVar = ""
	}
	logger.Info(fmt.Sprintf("Variable de entorno <%s> con valor %s", name, envVar))
	return strings.ToLower(envVar)
}

func setUpConfigApplication() map[string]interface{} {
	profile := loadEnvVar("SPRING_PROFILES_ACTIVE")
	if len(os.Args) > 1 {
		profile = os.Args[1]
	}
	var configData map[string]interface{}
	if profile == "local" {
		data := make(map[string]interface{})
		data["eureka.url"] = "http://localhost:8761/eureka"
		data["eureka.appId"] = "api-accounts"
		data["eureka.appName"] = "api-accounts"
		data["eureka.localhost"] = "true"
		data["server.port"] = 9092
		data["digital-money.keycloak.realm"] = "users"
		data["digital-money.keycloak.configUrl"] = "https://auth.digitalmoney.click/realms/users"
		data["digital-money.keycloak.clientId"] = "account"
		data["digital-money.keycloak.clientSecret"] = ""
		data["datasource.username"] = "api-accounts"
		data["datasource.password"] = "digital-money"
		data["datasource.hostname"] = "localhost"
		data["datasource.port"] = 8108
		data["datasource.db"] = "accounts_db"
		data["datasource.url"] = "${datasource.username}:${datasource.password}@tcp(${datasource.hostname}:${datasource.port})/${datasource.db}"
		configData = config.ProcessData(data)
	} else {
		configServer := loadEnvVar("CONFIG_SERVER")
		configData = config.LoadConfig(configServer, profile)
	}
	setUpConfig(configData)
	return configData
}

func setUpConfig(configData map[string]interface{}) {
	// EUREKA
	EUREKA_SERVER := config.GetString(configData["eureka.url"])
	APP_ID := config.GetString(configData["eureka.appId"])
	APP_NAME := config.GetString(configData["eureka.appName"])
	PORT := config.GetInteger(configData["server.port"])
	LOCALHOST := config.GetBool(configData["eureka.localhost"])
	eureka.SetUp(EUREKA_SERVER, APP_ID, APP_NAME, PORT, LOCALHOST)

	// KEYCLOAK
	REALM := config.GetString(configData["digital-money.keycloak.realm"])
	REALM_CONFIG_URL := config.GetString(configData["digital-money.keycloak.configUrl"])
	CLIENT_ID := config.GetString(configData["digital-money.keycloak.clientId"])
	CLIENT_SECRET := config.GetString(configData["digital-money.keycloak.clientSecret"])
	keycloak.SetUp(REALM, REALM_CONFIG_URL, CLIENT_ID, CLIENT_SECRET)
}
