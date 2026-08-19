package response

import (
	"github.com/gin-gonic/gin"
)

type Response struct {
	Code  int         `json:"status"`
	Data  interface{} `json:"data,omitempty"`
	Error string      `json:"error,omitempty"`
}

func NewReponse(code int, data interface{}, err error) Response {
	if code < 300 {
		return Response{code, data, ""}
	}
	return Response{code, nil, err.Error()}
}

func WebResponse(ctx *gin.Context, code int, data interface{}, err error) {
	if code < 300 {
		ctx.JSON(code, Response{code, data, ""})
		return
	}
	ctx.JSON(code, Response{code, nil, err.Error()})
	return
}

func WebResponseAbort(ctx *gin.Context, code int, data interface{}, err error) {
	if code < 300 {
		ctx.JSON(code, Response{code, data, ""})
		return
	}
	ctx.AbortWithStatusJSON(code, Response{code, nil, err.Error()})
	return
}