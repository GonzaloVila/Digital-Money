package com.digitalmoney.apicards.internal.cards;

import com.digitalmoney.apicards.internal.domains.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long>{
    Collection<Card> findByNumber(String number);
    Optional<Card> findByNumberAndAccountId(String number, Long accountId);
    Collection<Card> findByAccountId(Long accountId);
    Long deleteByIdAndAccountId(Long id, Long accountId);
    Optional<Card> findByIdAndAccountId(Long id, Long accountId);
}
