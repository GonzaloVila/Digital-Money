package account

import (
	"context"
	"errors"
	"github.com/DATA-DOG/go-sqlmock"
	"github.com/digital-money/Backend/api-accounts/internal/domain"
	"github.com/digital-money/Backend/api-accounts/pkg/query"
	"github.com/stretchr/testify/assert"
	"regexp"
	"testing"
)

func Test_GetAccountByIDAndUserID_Success(t *testing.T) {
	db, mock, err := sqlmock.New()
	assert.NoError(t, err)
	defer db.Close()

	columns := []string{"id", "alias", "cvu", "available_amount", "user_id"}
	rows := sqlmock.NewRows(columns)
	rows.AddRow(1, "banana.piano.hand", "0884523562451222222222", 20.00, "1")

	mock.ExpectQuery(regexp.QuoteMeta(query.GetAccountByIDAndUserID)).WillReturnRows(rows)

	repo := NewRepository(db)

	response := domain.Account{
		ID:              1,
		Alias:           "banana.piano.hand",
		Cvu:             "0884523562451222222222",
		AvailableAmount: 20.00,
		UserID:          "1",
	}

	acc, err := repo.GetAccountByIDAndUserID(context.Background(), "1", 1)
	assert.NoError(t, err)
	assert.Equal(t, response, acc)
}

func Test_GetAccountByIDAndUserID_Error(t *testing.T) {
	db, mock, err := sqlmock.New()
	assert.NoError(t, err)
	defer db.Close()

	mock.ExpectQuery(regexp.QuoteMeta(query.GetAccountByIDAndUserID)).WillReturnError(errors.New("forced for test"))

	repo := NewRepository(db)

	response := domain.Account{}

	acc, err := repo.GetAccountByIDAndUserID(context.Background(), "1", 1)
	assert.Error(t, err)
	assert.Equal(t, response, acc)
}

func Test_GetAccountByIDAndUserID_AccountNotFound_Error(t *testing.T) {
	db, mock, err := sqlmock.New()
	assert.NoError(t, err)
	defer db.Close()

	mock.ExpectQuery(regexp.QuoteMeta(query.GetAccountByIDAndUserID)).WillReturnError(errors.New("no rows in result"))

	repo := NewRepository(db)

	response := domain.Account{}

	acc, err := repo.GetAccountByIDAndUserID(context.Background(), "1", 1)
	assert.Error(t, err)
	assert.Equal(t, response, acc)
	assert.EqualError(t, err, "account not found")
}

func Test_GetAccountsByUser_Success(t *testing.T) {
	db, mock, err := sqlmock.New()
	assert.NoError(t, err)
	defer db.Close()

	columns := []string{"id", "alias", "cvu", "available_amount", "user_id"}
	rows := sqlmock.NewRows(columns)
	rows.AddRow(1, "banana.piano.hand", "0884523562451222222222", 20.00, "1")
	rows.AddRow(2, "banana.ice.hand", "0884523562451223332222", 200.00, "1")

	mock.ExpectQuery(regexp.QuoteMeta(query.GetAccountsByUser)).WillReturnRows(rows)

	repo := NewRepository(db)

	response := []domain.Account{
		{
			ID:              1,
			Alias:           "banana.piano.hand",
			Cvu:             "0884523562451222222222",
			AvailableAmount: 20.00,
			UserID:          "1",
		},
		{
			ID:              2,
			Alias:           "banana.ice.hand",
			Cvu:             "0884523562451223332222",
			AvailableAmount: 200.00,
			UserID:          "1",
		},
	}

	accs, err := repo.GetAccountsByUser(context.Background(), "1")
	assert.NoError(t, err)
	assert.Equal(t, response, accs)
}

func Test_GetAccountsByUser_Error(t *testing.T) {
	db, mock, err := sqlmock.New()
	assert.NoError(t, err)
	defer db.Close()

	mock.ExpectQuery(regexp.QuoteMeta(query.GetAccountsByUser)).WillReturnError(errors.New("forced for test"))

	repo := NewRepository(db)

	response := []domain.Account{}

	acc, err := repo.GetAccountsByUser(context.Background(), "1")
	assert.Error(t, err)
	assert.Equal(t, response, acc)
}

func Test_GetAccountsByUser_AccountNotFound_Error(t *testing.T) {
	db, mock, err := sqlmock.New()
	assert.NoError(t, err)
	defer db.Close()

	mock.ExpectQuery(regexp.QuoteMeta(query.GetAccountsByUser)).WillReturnError(errors.New("no rows in result"))

	repo := NewRepository(db)

	response := []domain.Account{}

	acc, err := repo.GetAccountsByUser(context.Background(), "1")
	assert.Error(t, err)
	assert.Equal(t, response, acc)
	assert.EqualError(t, err, "no rows in result")
}
