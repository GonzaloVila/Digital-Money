package config

import (
	"fmt"
	"net/http"
	"strconv"
	"strings"

	"github.com/Piszmog/cloudconfigclient/v2"
	"github.com/digital-money/Backend/api-accounts/pkg/utils"
)

func LoadConfig(url string, profile string) map[string]interface{} {
	configClient, err := cloudconfigclient.New(cloudconfigclient.Local(&http.Client{}, url))
	if err != nil {
		panic(err)
	}

	configuration, err := configClient.GetConfiguration("api-accounts", profile)
	if err != nil {
		panic(err)
	}
	configDataRaw := configuration.PropertySources[0].Source
	configDataProcessed := ProcessData(configDataRaw)
	return configDataProcessed
}

func ProcessData(configDataRaw map[string]interface{}) map[string]interface{} {
	configData := make(map[string]interface{})
	for k, v := range configDataRaw {
		if utils.IsType(v, utils.STRING) {
			configData[k] = replaceVariables(v.(string), configDataRaw)
		} else {
			configData[k] = v
		}
	}
	// for k,v := range configData {
	// 	fmt.Printf("%s = %v\n", k, v)
	// }
	return configData
}

func replaceVariables(value string, configDataRaw map[string]interface{}) string {
	vars := strings.Split(value, "$")
	if len(vars) >= 2 {
		vars2 := strings.Join(vars, "")
		vars3 := strings.Split(vars2, "}")
		if len(vars3) == 2 {
			vars4 := strings.Join(vars3, "")
			vars5 := strings.Split(vars4, ":")
			return strings.Join(vars5[1:len(vars5)], ":")
		} else {
			realValue := ""
			valueInConfigData := ""
			for _, v := range vars3 {
				if v != "" {
					indexFound := -1
					for ivv, vv := range v {
						if vv == rune('{') {
							indexFound = ivv + 1
							break
						}
					}
					if indexFound >= 0 {
						original := v[:indexFound-1]
						realValue += original
						key := v[indexFound:len(v)]
						valueInConfigData = fmt.Sprintf("%v", configDataRaw[key])
						realValue = fmt.Sprintf("%s%s", realValue, valueInConfigData)
					} else {
						realValue += value
					}

				}
			}
			return realValue
		}
	} else {
		return value
	}
}

func GetInteger(value interface{}) int {
	if value == nil {
		return 0
	}
	result, err := strconv.Atoi(fmt.Sprintf("%v", value))
	if err != nil {
		return 0
	}
	return result
}

func GetString(value interface{}) string {
	if value == nil {
		return ""
	}
	return value.(string)
}

func GetBool(value interface{}) bool {
	if value == "true" {
		return true
	}
	return false
}