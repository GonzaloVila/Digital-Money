package alias

import (
	"math/rand"
	"strings"
	"time"
)

type Service interface {
	GetAliasByID(id int) (*string, error)
	GetRandomAlias() (*string, error)
	BuildAlias() (*string, error)
}

type service struct {
	repository Repository
}

func (s *service) GetAliasByID(id int) (*string, error) {
	return s.repository.GetAliasByID(id)
}

func (s *service) GetRandomAlias() (*string, error) {
	rand.Seed(time.Now().UnixNano())
	total, err := s.repository.GetCountAlias()
	if err != nil {
		return nil, err
	}
	randomID := rand.Intn(*total) + 1
	alias, err := s.repository.GetAliasByID(randomID)
	if err != nil {
		return nil, err
	}
	return alias, nil
}

func (s *service) BuildAlias() (*string, error) {
	threeWords := make([]string, 3)

	for i := 0; i < len(threeWords); i++ {
		alias, err := s.GetRandomAlias()
		if err != nil {
			return nil, err
		}
		repeat := false
		for _, w := range threeWords {
			if w == *alias {
				repeat = true
			}
		}
		if repeat {
			i--
			continue
		}
		threeWords[i] = *alias
	}

	aliasBuilt := strings.Join(threeWords, ".")

	return &aliasBuilt, nil
}

func NewService(r Repository) Service {
	return &service{
		repository: r,
	}
}
