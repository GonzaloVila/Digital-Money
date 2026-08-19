package alias

import (
	"database/sql"
	"strings"

	"github.com/digital-money/Backend/api-accounts/pkg/query"
	"github.com/digital-money/Backend/api-accounts/pkg/web/errs"
)

type Repository interface {
	GetCountAlias() (*int, error)
	GetAliasByID(id int) (*string, error)
}

type repository struct {
	db *sql.DB
}

func (r *repository) GetCountAlias() (*int, error) {
	queryCount := query.CountAlias
	rowCount := r.db.QueryRow(queryCount)
	var total int
	err := rowCount.Scan(&total)
	if err != nil {
		return nil, errs.NewErr(err.Error(), 500)
	}
	return &total, nil
}

func (r *repository) GetAliasByID(id int) (*string, error) {
	query := query.GetRandomAlias
	row := r.db.QueryRow(query, id)
	var alias string
	err := row.Scan(&alias)
	if err != nil || alias == "" {
		if strings.Contains(err.Error(), "no rows in result") {
			return nil, errs.NewErr("alias not found", 404)
		}
		return nil, errs.NewErr(err.Error(), 500)
	}

	return &alias, nil
}

func NewRepository(db *sql.DB) Repository {
	return &repository{
		db: db,
	}
}
