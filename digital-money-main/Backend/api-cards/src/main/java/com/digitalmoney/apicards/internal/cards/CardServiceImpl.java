package com.digitalmoney.apicards.internal.cards;

import com.digitalmoney.apicards.clients.BinListClient;
import com.digitalmoney.apicards.internal.accounts.AccountService;
import com.digitalmoney.apicards.internal.domains.vo.Account;
import com.digitalmoney.apicards.internal.domains.dto.BinListResponse;
import com.digitalmoney.apicards.internal.domains.entity.Card;
import com.digitalmoney.apicards.pkg.exceptions.BadRequestException;
import com.digitalmoney.apicards.pkg.exceptions.ResourceAlreadyExistsException;
import com.digitalmoney.apicards.pkg.exceptions.ResourceNotFoundException;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Log4j
@Service
public class CardServiceImpl implements CardService {
    private CardRepository cardRepository;
    private AccountService accountService;
    private BinListClient binListClient;
    private final List<String> TYPES_CARD = Arrays.asList("debit", "credit");

    @Autowired
    public CardServiceImpl(CardRepository cardRepository, AccountService accountService, BinListClient binListClient) {
        this.cardRepository = cardRepository;
        this.accountService = accountService;
        this.binListClient = binListClient;
    }

    @SneakyThrows
    @Override
    public Card createCard(Card card, String userID) {
        checkDateExpired(card.getDateExpired());
        Account account = accountService.getAccountByUser();
        Collection<Card> cards = cardRepository.findByNumber(card.getNumber());
        if(cards.isEmpty()){
            ResponseEntity<BinListResponse> responseBinList = binListClient.getInfo(card.getNumber());
            if (!TYPES_CARD.contains(responseBinList.getBody().getType())){
                throw new BadRequestException("invalid card, only credit or debit cards are allowed");
            }
            card.setCompany(responseBinList.getBody().getScheme());
            card.setType(responseBinList.getBody().getType());
            card.setAccountId(account.getId());
            card.setId(null);
            cardRepository.save(card);
            return card;
        }
        throw new ResourceAlreadyExistsException("card already exists");
    }

    @SneakyThrows
    @Override
    public void deleteCardUserByID(Long cardID, String userID) {
        Account account = accountService.getAccountByUser();
        Long deleted = cardRepository.deleteByIdAndAccountId(cardID, account.getId());
        if (deleted != 1) {
            throw new ResourceNotFoundException("card does not exists");
        }
    }

    @SneakyThrows
    @Override
    public Card getCardUserByID(Long cardID, String userID) {
        Account account = accountService.getAccountByUser();
        Optional<Card> cardSaved = cardRepository.findByIdAndAccountId(cardID, account.getId());
        if (cardSaved.isPresent()) {
            Card card = cardSaved.get();
            if (card.getAccountId().equals(account.getId()) && account.getUser_id().equals(userID))
                return card;
        }
        throw new ResourceNotFoundException("card does not exists");
    }

    @SneakyThrows
    @Override
    public Collection<Card> getAllCardsByUSer(String userID){
        Account account = accountService.getAccountByUser();
        Collection<Card> cards = cardRepository.findByAccountId(account.getId());
        if (account.getUser_id().equals(userID)) {
            return cards;
        }
        throw new ResourceNotFoundException("None card was found");
    }

    @SneakyThrows
    public Boolean checkDateExpired(String dateExpired) {
        YearMonth date = convertTextToYearMonth(dateExpired);
        LocalDate d1 = date.atEndOfMonth();
        LocalDate d2 = YearMonth.now().atDay(LocalDate.now().getDayOfMonth());
        if(d1.compareTo(d2) <=0) {
            throw new BadRequestException("Date of expired must be a future date");
        }
        return true;
    }

    /**Convierte el string a YearMonth */
    public YearMonth convertTextToYearMonth(String dateStr){
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MM-yyyy");
        YearMonth date = YearMonth.parse(dateStr, dateTimeFormatter);
        return date;
    }

}
