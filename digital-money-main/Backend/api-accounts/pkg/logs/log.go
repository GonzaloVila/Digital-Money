package logs

import (
	"fmt"
	"log"
	"strings"
)

type Log interface {
	Info(message string, args ...any)
	Error(message string, args ...any)
	Warning(message string, args ...any)
	Fatal(message string, args ...any)
}

type logger struct {
	Service string
}

func NewLog(service string) Log {
	return &logger {
		Service: strings.ToUpper(service),
	}
}

func (l *logger) Info(message string, args ...any) {
	fmt.Println(formatLog(l.Service, "INFO", fmt.Sprintf(message, args...)))
}

func (l *logger) Error(message string, args ...any) {
	fmt.Println(formatLog(l.Service, "ERROR", fmt.Sprintf(message, args...)))
}

func (l *logger) Warning(message string, args ...any) {
	fmt.Println(formatLog(l.Service, "WARNING", fmt.Sprintf(message, args...)))
}

func (l *logger) Fatal(message string, args ...any)  {
	log.Fatal(formatLog(l.Service, "ERROR-FATAL", fmt.Sprintf(message, args...)))
}

func formatLog(service string, typeLog string, message string) string {
	return fmt.Sprintf("[%s] [%s] %v", strings.ToUpper(service), strings.ToUpper(typeLog), message)
}