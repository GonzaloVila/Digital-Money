package account_test

import "github.com/stretchr/testify/mock"

type MockRepository struct {
	mock.Mock
}

func NewMockRepo(mock mock.Mock) MockRepository {
	return MockRepository{
		mock,
	}
}
