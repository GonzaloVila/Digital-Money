package domain

type Account struct {
	ID              int64   `json:"id"`
	Alias           string  `json:"alias"`
	Cvu             string  `json:"cvu"`
	AvailableAmount float64 `json:"available_amount"`
	UserID          string  `json:"user_id"`
	Status          Status  `json:"status"`
}

type AccountBalance struct {
	ID              int64   `json:"id"`
	Cvu             string  `json:"cvu"`
	AvailableAmount float64 `json:"available_amount"`
}

type Status string

var (
	ACTIVE   Status = "active"
	INACTIVE Status = "inactive"
	CLOSE    Status = "closed"
	BLOCKED Status = "bloacked"
)
