package com.digitalmoney.apicards.internal.cards;

import com.digitalmoney.apicards.internal.domains.entity.Card;

import java.util.Collection;

public interface CardService {
    Card createCard(Card card, String userID);
    void deleteCardUserByID(Long cardID, String userID);
    Card getCardUserByID(Long cardID, String userID);
    Collection<Card> getAllCardsByUSer(String userID);
}
