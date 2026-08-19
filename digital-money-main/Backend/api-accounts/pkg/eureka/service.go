package eureka

import (
	"context"
	"io"
	"net/http"
	"os"
	"os/signal"
	"time"

	"github.com/digital-money/Backend/api-accounts/pkg/logs"
	"github.com/digital-money/Backend/api-accounts/pkg/network"
	"github.com/procyon-projects/chrono"
)

var (
	EUREKA_SERVER = ""
	APP_ID        = ""
	APP_NAME      = ""
	PORT          = 0
	HOSTNAME      = ""
	IP_ADDRESS    = ""
	SETUP         = false
)

type Status string

var (
	STARTING Status = "STARTING"
	UP       Status = "UP"
	DOWN     Status = "DOWN"
)

var logger = logs.NewLog("EUREKA-SERVICE")

func buildEurekaUrl(paths ...string) string {
	path := ""
	for _, v := range paths {
		path = path + "/" + v
	}
	base := EUREKA_SERVER + "/apps" + path
	return base
}

func SetUp(eurekaServer string, appId string, appName string, port int, localhost bool) {
	EUREKA_SERVER = eurekaServer
	APP_ID = appId
	APP_NAME = appName
	PORT = port
	if (localhost) {
		HOSTNAME = "localhost"
		IP_ADDRESS = "127.0.0.1"
	} else {
		HOSTNAME = network.SafeLocalIP()
		IP_ADDRESS = network.SafeLocalIP()
	}
	SETUP = true
}

func RegisterApp() bool {
	status := string(STARTING)
	jsonEureka := eurekaBody(APP_ID, APP_NAME, int32(PORT), HOSTNAME, IP_ADDRESS, status)
	res, err := http.Post(buildEurekaUrl(APP_NAME), "application/json", jsonEureka)
	if err != nil {
		logger.Warning("cannot register in eureka: %s", err.Error())
		return false
	}
	defer res.Body.Close()
	resBody, err := io.ReadAll(res.Body)
	if err != nil {
		logger.Warning("cannot register in eureka: %s", err.Error())
		return false
	}
	if res.StatusCode >= 400 {
		logger.Warning("cannot register in eureka: %s", string(resBody))
		return false
	}
	logger.Info("aplicacion registrada con eureka")
	return true
}

func UpdateAppStatus(statustoUpdate Status) bool {
	status := string(statustoUpdate)
	jsonEureka := eurekaBody(APP_ID, APP_NAME, int32(PORT), HOSTNAME, IP_ADDRESS, status)
	res, err := http.Post(buildEurekaUrl(APP_NAME), "application/json", jsonEureka)
	if err != nil {
		logger.Warning("cannot update status in eureka: %s", err.Error())
		return false
	}
	defer res.Body.Close()
	resBody, err := io.ReadAll(res.Body)
	if err != nil {
		logger.Warning("cannot update status in eureka: %s", err.Error())
		return false
	}
	if res.StatusCode >= 400 {
		logger.Warning("cannot update status in eureka: %s", string(resBody))
		return false
	}
	logger.Info("status actualizado en eureka")
	return true
}

func LiveApp() {
	c := make(chan bool)
	task := ScheduleRegisterApp(c)
	if <-c {
		task.Cancel()
		UpdateAppStatus(UP)
		task := ScheduleHeartbeat()
		c := make(chan os.Signal)
	
		signal.Notify(c, os.Interrupt)
	
		go func() {
			select {
			case signal := <-c:
				_ = signal
				task.Cancel()
				DownApp()
				os.Exit(0)
			}
		}()
	}
}

func DownApp() {
	UpdateAppStatus(DOWN)
	DeleteApp()
	logger.Info("aplicacion desregistrada de eureka")
}

func DeleteApp() bool {
	req, err := http.NewRequest("DELETE", buildEurekaUrl(APP_NAME, APP_ID), nil)
	if err != nil {
		logger.Warning("cannot delete app from eureka: %s", err.Error())
		return false
	}
	_, err = http.DefaultClient.Do(req)
	if err != nil {
		logger.Warning("cannot delete app from eureka: %s", err.Error())
		return false
	}
	logger.Info("aplicacion eliminada de eureka")
	return true
}

func SendHeartbeat() bool {
	req, err := http.NewRequest("PUT", buildEurekaUrl(APP_NAME, APP_ID), nil)
	if err != nil {
		logger.Warning("cannot send heartbeat to eureka: %s", err.Error())
		return false
	}
	_, err = http.DefaultClient.Do(req)
	if err != nil {
		logger.Warning("cannot send heartbeat to eureka: %s", err.Error())
		return false
	}
	return true
}

func ScheduleHeartbeat() chrono.ScheduledTask {
	taskScheduler := chrono.NewDefaultTaskScheduler()
	task, err := taskScheduler.ScheduleWithFixedDelay(func(ctx context.Context) {
		SendHeartbeat()
	}, 25*time.Second)
	if err != nil {
		logger.Warning("cannot schedule send heartbeat to eureka: %s", err.Error())
		return nil
	}
	return task
}

func ScheduleRegisterApp(out chan<- bool) chrono.ScheduledTask {
	taskScheduler := chrono.NewDefaultTaskScheduler()
	task, err := taskScheduler.ScheduleWithFixedDelay(func(ctx context.Context) {
		try := RegisterApp()
		if try {
			out <- true
		}
	}, 30*time.Second)
	if err != nil {
		logger.Warning("cannot schedule register app in eureka: %s", err.Error())
		return nil
	}
	return task
}
