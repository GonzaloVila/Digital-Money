package utils

func InSliceStr(value string, slice []string) bool {
	for _, e := range slice {
		if value == e {
			return true
		}
	}
	return false
}

func InSliceInt(value int, slice []int) bool {
	for _, e := range slice {
		if value == e {
			return true
		}
	}
	return false
}

type Type string

var (
	INT Type = "int"
	FLOAT Type = "float"
	STRING Type = "string"
	BOOL Type = "bool"
)

func IsType(value interface{}, typeValue Type) bool {
	switch value.(type) {
	case int,int16,int32,int64:
		return typeValue == INT
	case float32,float64:
		return typeValue == FLOAT
	case string:
		return typeValue == STRING
	case bool:
		return typeValue == BOOL
	default:
		return false
	}

}