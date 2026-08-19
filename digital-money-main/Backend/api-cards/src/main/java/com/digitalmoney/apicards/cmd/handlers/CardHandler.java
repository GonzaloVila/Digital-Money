package com.digitalmoney.apicards.cmd.handlers;

import com.digitalmoney.apicards.internal.cards.CardService;
import com.digitalmoney.apicards.internal.domains.dto.CardDTO;
import com.digitalmoney.apicards.internal.domains.entity.Card;
import com.digitalmoney.apicards.internal.domains.web.WebResponse;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Collection;

@RestController
@RequestMapping("/cards")
@CrossOrigin("*")
public class CardHandler {

    private CardService cardService;

    @Autowired
    public CardHandler(CardService cardService) {
        this.cardService = cardService;
    }


    @GetMapping("/health")
    public ResponseEntity<?> healthCheckCardsHandler() {
        return WebResponse.ok("API-CARDS /cards is working and healthy");
    }

    @SneakyThrows
    @PostMapping("/create")
    public ResponseEntity<?> createCard(CardDTO data){
        String userID = SecurityContextHolder.getContext().getAuthentication().getName();
        Card newCard = cardService.createCard(data.mapToCard(), userID);
        return WebResponse.ok(newCard);
    }

    @SneakyThrows
    @PostMapping("/card")
    public ResponseEntity<?> getCardUserByID(@Valid CardDTO data){
        Long cardID = data.getCard_id();
        String userID = SecurityContextHolder.getContext().getAuthentication().getName();
        Card card = cardService.getCardUserByID(cardID, userID);
        return WebResponse.ok(card);
    }

    @SneakyThrows
    @PostMapping("/all")
    public ResponseEntity<?> getAllCardsByUser(){
        String userID = SecurityContextHolder.getContext().getAuthentication().getName();
        Collection<Card> cards = cardService.getAllCardsByUSer(userID);
        return WebResponse.ok(cards);
    }

    @SneakyThrows
    @PostMapping("/delete")
    @Transactional
    public ResponseEntity<?> deleteCardByID(CardDTO data){
        Long cardID = data.getCard_id();
        String userID = SecurityContextHolder.getContext().getAuthentication().getName();
        cardService.deleteCardUserByID(cardID, userID);
        return WebResponse.ok(HttpStatus.NO_CONTENT, "no_content");
    }
}
