package handler_test

import (
	"context"
	"github.com/digital-money/Backend/api-accounts/cmd/server/handler"
	"github.com/digital-money/Backend/api-accounts/internal/domain"
	"github.com/gin-gonic/gin"
	"github.com/stretchr/testify/mock"
)

type MockServiceAccount struct {
	mock.Mock
}

func (m *MockServiceAccount) GetAccountByIDAndUserID(ctx context.Context, userID string, accountID int64) (*domain.Account, error) {
	args := m.Called(userID, accountID)
	return args.Get(0).(*domain.Account), args.Error(1)
}

func (m *MockServiceAccount) GetAccountsByUser(ctx context.Context, userID string) ([]domain.Account, error) {
	args := m.Called(userID)
	return args.Get(0).([]domain.Account), args.Error(1)
}
func (m *MockServiceAccount) GetAccountByID(ctx context.Context, accountID int64) (*domain.Account, error) {
	args := m.Called(accountID)
	return args.Get(0).(*domain.Account), args.Error(1)
}

func (m *MockServiceAccount) Create(ctx context.Context, userID string) (*domain.Account, error) {
	args := m.Called(userID)
	return args.Get(0).(*domain.Account), args.Error(1)
}

func (m *MockServiceAccount) UpdateAlias(ctx context.Context, alias string, userID string, accountID int64) (string, error) {
	args := m.Called(alias, userID, accountID)
	return args.Get(0).(string), args.Error(1)
}

func createServerAccount(accountService *MockServiceAccount) *gin.Engine {

	acc := handler.NewAccount(accountService)
	r := gin.Default()

	ar := r.Group("/accounts")

	ar.GET("/:account-id", acc.GetAccountUserByID())
	ar.POST("/create", acc.Create())
	ar.PATCH("/:account-id", acc.UpdateAlias())

	return r
}

/*
func Test_HandlerAccount_GetAccountByIDAndUserID_Ok(t *testing.T) {

	account := domain.Account{
		ID:              1,
		Alias:           "sock.table.banana",
		Cvu:             "0000002541252002123213",
		AvailableAmount: 200.0,
		UserID:          "1",
	}

	respBody, _ := json.Marshal(gin.H{
		"data": account,
	})

	accService := new(MockServiceAccount)
	accService.On("Get", 1).Return(account, nil)

	r := createServerAccount(accService, trService)

	req := httptest.NewRequest(http.MethodGet, "/accounts/1", nil)
	recorder := httptest.NewRecorder()

	r.ServeHTTP(recorder, req)

	assert.Equal(t, 200, recorder.Code)
	assert.Equal(t, respBody, recorder.Body.Bytes())

}
*/
