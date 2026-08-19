package eureka

import (
	"bytes"
	"encoding/json"
	"fmt"
)

type EurekaRegister struct {
	Instance Instance `json:"instance"`
}

type Instance struct {
	InstanceID string `json:"instanceId"`
	HostName string `json:"hostName"`
	App string `json:"app"`
	VipAddress string `json:"vipAddress"`
	SecureVipAddress string `json:"secureVipAddress"`
	IpAddr string `json:"ipAddr"`
	Status string `json:"status"`
	Port Port `json:"port"`
	SecurePort Port `json:"securePort"`
	HealthCheckUrl string `json:"healthCheckUrl"`
	StatusPageUrl string `json:"statusPageUrl"`
	HomePageUrl string `json:"homePageUrl"`
	DataCenterInfo DataCenterInfo `json:"dataCenterInfo"`
}

type Port struct {
	Port int32 `json:"$"`
	Enabled string `json:"@enabled"`
}

type DataCenterInfo struct {
	Class string `json:"@class"`
	Name string `json:"name"`
}

func buildEurekaBody(appId string, appName string, port int32, hostName string, ipAddress string, status string) EurekaRegister {
	return EurekaRegister{
		Instance: Instance{
			InstanceID: appId,
			HostName: hostName,
			App: appName,
			VipAddress: appName,
			SecureVipAddress: appName,
			IpAddr: ipAddress,
			Status: status,
			Port: Port{
				Port: port,
				Enabled: "true",
			},
			SecurePort: Port{
				Port: port + 400,
				Enabled: "false",
			},
			HealthCheckUrl: fmt.Sprintf("http://%s:%d/accounts/health", hostName, port),
			StatusPageUrl: fmt.Sprintf("http://%s:%d/accounts/status", hostName, port),
			HomePageUrl: fmt.Sprintf("http://%s:%d", hostName, port),
			DataCenterInfo: DataCenterInfo{
				Class: "com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo",
				Name: "MyOwn",
			},
		},
	}
}

func jsonEurekaBody(appId string, appName string, port int32, hostName string, ipAddress string, status string) []byte {
	data := buildEurekaBody(appId, appName, port, hostName, ipAddress, status)
	json, err := json.Marshal(data)
	if err != nil {
		fmt.Println(err.Error())
		return nil
	}
	return json
}

func eurekaBody(appId string, appName string, port int32, hostName string, ipAddress string, status string) *bytes.Buffer {
	data := jsonEurekaBody(appId, appName, port, hostName, ipAddress, status)
	buffer := bytes.NewBuffer(data)
	return buffer
}