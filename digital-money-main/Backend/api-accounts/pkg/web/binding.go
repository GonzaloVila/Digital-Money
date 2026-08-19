package web

import (
	"encoding/json"
	"errors"
	"fmt"
	"net/http"
	"reflect"
	"strconv"
	"strings"

	"github.com/digital-money/Backend/api-accounts/pkg/web/response"
	"github.com/gin-gonic/gin"
	"github.com/go-playground/validator/v10"
)

func JSONToStruct(ctx *gin.Context, request interface{}, structure interface{}) bool {
	if err := ctx.ShouldBindJSON(request); err != nil {
		e := errors.New(ErrorBindingJSON(structure, err))
		ctx.JSON(http.StatusUnprocessableEntity, response.NewReponse(http.StatusUnprocessableEntity, nil, e))
		return false
	}
	return true
}

func FormToStruct(ctx *gin.Context, request interface{}, structure interface{}) bool {
	if err := ctx.ShouldBind(request); err != nil {
		e := errors.New(ErrorBindingForm(structure, err))
		ctx.JSON(http.StatusUnprocessableEntity, response.NewReponse(http.StatusUnprocessableEntity, nil, e))
		return false
	}
	return true
}

func ErrorBindingForm(req interface{}, err error) string {
	switch e := err.(type) {
	case validator.ValidationErrors:
		return ValidationError(req, e, "form")
	case *strconv.NumError:
		return NumError(e)
	default:
		return err.Error()
	}
}

func ErrorBindingJSON(req interface{}, err error) string {
	switch e := err.(type) {
	case validator.ValidationErrors:
		return ValidationError(req, e, "json")
	case *json.UnmarshalTypeError:
		return UnmarshalError(e)
	case *json.SyntaxError:
		return InvalidSyntaxError(e)
	default:
		return "internal server error"
	}
}

func InvalidSyntaxError(err *json.SyntaxError) string {
	return "invalid syntax."
}

func ValidationError(req interface{}, err validator.ValidationErrors, tag string) string {
	t := reflect.TypeOf(req)
	format := "field '%s' is required."
	if len(err) > 1 {
		format = "fields '%s' are required."
	}
	missingFields := []string{}
	for _, fe := range err {
		f, _ := t.FieldByName(fe.StructField())
		name, ok := f.Tag.Lookup(tag)
		if !ok {
			continue
		}
		missingFields = append(missingFields, name)
	}
	return fmt.Sprintf(format, strings.Join(missingFields, ", "))
}

func UnmarshalError(err *json.UnmarshalTypeError) string {
	return fmt.Sprintf("%s must be of type %s and received %s", err.Field, err.Type, err.Value)
}

func NumError(err *strconv.NumError) string {
	msg := strings.Split(err.Error(), "\"")
	currentValue := msg[1]
	correctFormat := strings.ToLower(strings.Split(strings.Split(msg[0], ".")[1], ":")[0][5:])
	return fmt.Sprintf("%s must be of type %s",  currentValue, correctFormat)
}
