package errs

type Error struct {
	Msg string
	Code int
}

func (e *Error) Error() string {
	return e.Msg
}

func (e *Error) StatusCode() int {
	return e.Code
}

func NewErr(msg string, code int) *Error {
	return &Error{
		Msg: msg,
		Code: code,
	}
}