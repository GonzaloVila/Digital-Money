package account

import (
	"context"
	"database/sql"
	"strings"

	"github.com/digital-money/Backend/api-accounts/internal/domain"
	"github.com/digital-money/Backend/api-accounts/pkg/query"
	"github.com/digital-money/Backend/api-accounts/pkg/web/errs"
)

type Repository interface {
	GetAccountByIDAndUserID(ctx context.Context, userID string, accountID int64) (*domain.Account, error)
	GetAccountByCVUAndUserID(ctx context.Context, userID string, accountCVU string) (*domain.Account, error)
	GetAccountByUser(ctx context.Context, userID string) (*domain.Account, error)
	GetAccountByID(ctx context.Context, accountID int64) (*domain.Account, error)
	Create(ctx context.Context, a domain.Account) (*domain.Account, error)
	UpdateAlias(ctx context.Context, alias string, userID string, accountID int64) error
	UpdateBalanceByCVU(ctx context.Context, amount float64, userID string, accountCVU string) error
	UpdateStatus(ctx context.Context, userID string, status domain.Status) error
	ExistsAlias(alias string) bool
	ExistsCVU(cvu string) bool
}

type repository struct {
	db *sql.DB
}

func NewRepository(db *sql.DB) Repository {
	return &repository{
		db: db,
	}
}

func (r *repository) GetAccountByIDAndUserID(ctx context.Context, userID string, accountID int64) (*domain.Account, error) {
	query := query.GetAccountByIDAndUserID
	row := r.db.QueryRow(query, userID, accountID)

	var a domain.Account
	err := row.Scan(&a.ID, &a.Alias, &a.Cvu, &a.AvailableAmount, &a.UserID, &a.Status)
	if err != nil {
		if strings.Contains(err.Error(), "no rows in result") {
			return nil, errs.NewErr("account not found", 404)
		}
		return nil, errs.NewErr(err.Error(), 507)
	}

	return &a, nil
}

func (r *repository) GetAccountByCVUAndUserID(ctx context.Context, userID string, accountCVU string) (*domain.Account, error) {
	query := query.GetAccountByCVUAndUserID

	row := r.db.QueryRow(query, userID, accountCVU)

	var a domain.Account
	err := row.Scan(&a.ID, &a.Alias, &a.Cvu, &a.AvailableAmount, &a.UserID, &a.Status)
	if err != nil {
		if strings.Contains(err.Error(), "no rows in result") {
			return nil, errs.NewErr("account not found", 404)
		}
		return nil, errs.NewErr(err.Error(), 507)
	}

	return &a, nil
}

func (r *repository) GetAccountByUser(ctx context.Context, userID string) (*domain.Account, error) {
	query := query.GetAccountByUser

	row := r.db.QueryRow(query, userID)

	var a domain.Account
	err := row.Scan(&a.ID, &a.Alias, &a.Cvu, &a.AvailableAmount, &a.UserID, &a.Status)
	if err != nil {
		if strings.Contains(err.Error(), "no rows in result") {
			return nil, errs.NewErr("account not found", 404)
		}
		return nil, errs.NewErr(err.Error(), 507)
	}

	return &a, nil
}

func (r *repository) GetAccountByID(ctx context.Context, accountID int64) (*domain.Account, error) {
	query := query.GetAccountByID

	row := r.db.QueryRow(query, accountID)

	var a domain.Account
	err := row.Scan(&a.ID, &a.Alias, &a.Cvu, &a.AvailableAmount, &a.UserID, &a.Status)
	if err != nil {
		if strings.Contains(err.Error(), "no rows in result") {
			return nil, errs.NewErr("account not found", 404)
		}
		return nil, errs.NewErr(err.Error(), 507)
	}
	return &a, nil
}

func (r *repository) Create(ctx context.Context, a domain.Account) (*domain.Account, error) {
	query := query.CreateAccount
	stmt, err := r.db.Prepare(query)
	if err != nil {
		return nil, errs.NewErr(err.Error(), 507)
	}

	res, err := stmt.Exec(&a.Alias, &a.Cvu, &a.AvailableAmount, &a.UserID, &a.Status)
	if err != nil {
		return nil, errs.NewErr(err.Error(), 507)
	}
	id, err := res.LastInsertId()
	if err != nil {
		return nil, errs.NewErr(err.Error(), 507)
	}
	a.ID = id
	return &a, nil
}

func (r *repository) UpdateAlias(ctx context.Context, alias string, userID string, accountID int64) error {
	query := query.UpdateAlias
	stmt, err := r.db.Prepare(query)
	if err != nil {
		return err
	}

	res, err := stmt.Exec(alias, userID, accountID)
	if err != nil {
		return errs.NewErr(err.Error(), 507)
	}

	_, err = res.RowsAffected()
	if err != nil {
		return errs.NewErr(err.Error(), 507)
	}
	return nil
}

func (r *repository) UpdateBalanceByCVU(ctx context.Context, amount float64, userID string, accountCVU string) error {
	query := query.UpdateAmount
	stmt, err := r.db.Prepare(query)
	if err != nil {
		return err
	}

	res, err := stmt.Exec(amount, userID, accountCVU)
	if err != nil {
		return errs.NewErr(err.Error(), 507)
	}

	_, err = res.RowsAffected()
	if err != nil {
		return errs.NewErr(err.Error(), 507)
	}
	return nil
}

func (r *repository) UpdateStatus(ctx context.Context, userID string, status domain.Status) error {
	query := query.UpdateStatus
	stmt, err := r.db.Prepare(query)
	if err != nil {
		return err
	}

	res, err := stmt.Exec(string(status), userID)
	if err != nil {
		return errs.NewErr(err.Error(), 507)
	}

	_, err = res.RowsAffected()
	if err != nil {
		return errs.NewErr(err.Error(), 507)
	}
	return nil
}

func (r *repository) ExistsAlias(alias string) bool {
	query := query.ExistsAlias
	row := r.db.QueryRow(query, alias)
	err := row.Scan(&alias)
	return err == nil
}

func (r *repository) ExistsCVU(cvu string) bool {
	query := query.ExistsCVU
	row := r.db.QueryRow(query, cvu)
	err := row.Scan(&cvu)
	return err == nil
}

func (r *repository) ValidateAccountOwner(userID string, accountID int) bool {
	query := query.GetAccountByIDAndUserID
	row := r.db.QueryRow(query, userID, accountID)
	var a domain.Account
	err := row.Scan(&a.ID, &a.Alias, &a.Cvu, &a.AvailableAmount, &a.UserID, &a.Status)
	return err == nil
}
