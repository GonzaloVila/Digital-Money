package com.digitalmoney.apitransactions.internal.cards;

import com.digitalmoney.apitransactions.internal.domains.dto.card.CardDTO;
import com.digitalmoney.apitransactions.internal.domains.dto.card.CardUserDTO;
import com.digitalmoney.apitransactions.internal.domains.vo.Card;
import com.digitalmoney.apitransactions.pkg.exceptions.ResourceNotFoundException;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Log4j
@Service
public class CardService {
    private CardRepository cardRepository;

    @Autowired
    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    @SneakyThrows
    public Card getCardByID(Long cardID, Long accountID) {
        CardUserDTO cardUserDTO = CardUserDTO.builder().account_id(accountID).card_id(cardID).build();
        CardDTO response = cardRepository.getCardByID(cardUserDTO).getBody();
        if (response.getData() == null) {
            throw new ResourceNotFoundException("cards does not exists");
        }
        return response.getData();
    }

}
