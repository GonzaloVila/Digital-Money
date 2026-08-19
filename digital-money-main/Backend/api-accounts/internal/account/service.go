package account

import (
	"context"
	"encoding/binary"
	"fmt"

	"github.com/digital-money/Backend/api-accounts/internal/alias"
	"github.com/digital-money/Backend/api-accounts/internal/domain"
	"github.com/digital-money/Backend/api-accounts/pkg/logs"
	"github.com/digital-money/Backend/api-accounts/pkg/web/errs"
	"github.com/google/uuid"
)

var logger = logs.NewLog("ACCOUNT_SERVICE")

type Service interface {
	GetAccountByIDAndUserID(ctx context.Context, userID string, accountID int64) (*domain.Account, error)
	GetAccountByCVUAndUserID(ctx context.Context, userID string, cvu string) (*domain.Account, error)
	GetAccountByUser(ctx context.Context, userID string) (*domain.Account, error)
	GetAccountByID(ctx context.Context, accountID int64) (*domain.Account, error)
	Create(ctx context.Context, userID string) (*domain.Account, error)
	UpdateAlias(ctx context.Context, alias string, userID string, accountID int64) (string, error)
	UpdateBalanceByCVUAndUserID(ctx context.Context, amount float64, userID string, accountCVU string) (*domain.Account, error)
	ActiveAccount(ctx context.Context, userID string) error
}

type service struct {
	repository   Repository
	aliasService alias.Service
}

func (s *service) GetAccountByIDAndUserID(ctx context.Context, userID string, accountID int64) (*domain.Account, error) {
	account, err := s.repository.GetAccountByIDAndUserID(ctx, userID, accountID)
	if err != nil {
		logger.Error(err.Error())
		return nil, err
	}
	return account, nil
}

func (s *service) GetAccountByCVUAndUserID(ctx context.Context, userID string, cvu string) (*domain.Account, error) {
	account, err := s.repository.GetAccountByCVUAndUserID(ctx, userID, cvu)
	if err != nil {
		logger.Error(err.Error())
		return nil, err
	}
	return account, nil
}

func (s *service) GetAccountByUser(ctx context.Context, userID string) (*domain.Account, error) {
	account, err := s.repository.GetAccountByUser(ctx, userID)
	if err != nil {
		logger.Error(err.Error())
		return nil, err
	}
	return account, nil
}

func (s *service) GetAccountByID(ctx context.Context, accountID int64) (*domain.Account, error) {
	return s.repository.GetAccountByID(ctx, accountID)
}

func (s *service) Create(ctx context.Context, userID string) (*domain.Account, error) {
	exists, err := s.repository.GetAccountByUser(ctx, userID)
	if exists != nil {
		return nil, errs.NewErr("you already have an active account", 409)
	}
	alias, err := s.generateAlias()
	if err != nil {
		logger.Error(err.Error())
		return nil, err
	}
	cvu, err := s.generateCVU()
	if err != nil {
		logger.Error(err.Error())
		return nil, err
	}
	acc := domain.Account{
		Alias:           alias,
		Cvu:             cvu,
		AvailableAmount: 0.0,
		UserID:          userID,
		Status:          domain.INACTIVE,
	}

	account, err := s.repository.Create(ctx, acc)
	if err != nil {
		logger.Error(err.Error())
		return nil, err
	}

	return account, nil
}

func (s *service) UpdateAlias(ctx context.Context, alias string, userID string, accountID int64) (string, error) {
	account, err := s.repository.GetAccountByIDAndUserID(ctx, userID, accountID)
	if err != nil {
		logger.Error(err.Error())
		return "", err
	}

	if account.UserID != userID {
		return "", errs.NewErr("account not found", 404)
	}

	if s.ExistsAlias(alias) {
		return "", errs.NewErr("alias already exists, please try with other", 409)
	}

	err = s.repository.UpdateAlias(ctx, alias, userID, accountID)
	if err != nil {
		logger.Error(err.Error())
		return "", err
	}

	return alias, nil
}

func (s *service) UpdateBalanceByCVUAndUserID(ctx context.Context, amount float64, userID string, accountCVU string) (*domain.Account, error) {
	err := s.repository.UpdateBalanceByCVU(ctx, amount, userID, accountCVU)
	if err != nil {
		logger.Error(err.Error())
		return nil, err
	}
	update, err := s.repository.GetAccountByCVUAndUserID(ctx, userID, accountCVU)
	return update, nil
}

func (s *service) ExistsCVU(cvu string) bool {
	return s.repository.ExistsCVU(cvu)
}

func (s *service) ExistsAlias(alias string) bool {
	return s.repository.ExistsAlias(alias)
}

func (s *service) generateCVU() (string, error) {
	uuidValue, err := uuid.NewUUID()
	if err != nil {
		return "", errs.NewErr("failed generate cvu", 500)
	}
	uuidInt := binary.BigEndian.Uint64(uuidValue[0:8])
	return fmt.Sprint(uuidInt), nil
}

func (s *service) generateAlias() (string, error) {
	alias, err := s.aliasService.BuildAlias()
	if err != nil {
		return "", err
	}
	if s.ExistsAlias(*alias) {
		return s.generateAlias()
	}
	return *alias, nil
}

func (s *service) ActiveAccount(ctx context.Context, userID string) error {
	account, err := s.repository.GetAccountByUser(ctx, userID)
	if err != nil {
		logger.Error(err.Error())
		return err
	}
	if account.Status == domain.ACTIVE {
		return nil
	}
	err = s.repository.UpdateStatus(ctx, userID, domain.ACTIVE)
	if err != nil {
		logger.Error(err.Error())
		return err
	}
	return nil
}

func NewService(r Repository, sa alias.Service) Service {
	return &service{
		repository:   r,
		aliasService: sa,
	}
}
