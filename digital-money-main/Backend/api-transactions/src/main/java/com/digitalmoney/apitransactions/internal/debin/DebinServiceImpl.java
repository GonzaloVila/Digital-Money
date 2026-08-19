package com.digitalmoney.apitransactions.internal.debin;

import com.digitalmoney.apitransactions.internal.accounts.AccountService;
import com.digitalmoney.apitransactions.internal.cards.CardService;
import com.digitalmoney.apitransactions.internal.domains.entity.Debin;
import com.digitalmoney.apitransactions.internal.domains.vo.Account;
import com.digitalmoney.apitransactions.internal.domains.vo.Card;
import com.digitalmoney.apitransactions.internal.transactions.TransactionsService;
import com.digitalmoney.apitransactions.pkg.exceptions.DebinException;
import com.digitalmoney.apitransactions.pkg.exceptions.UnauthorizedException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Component
public class DebinServiceImpl implements DebinService {

    final String debitCard = "debit";

    private DebinRepository repository;
    private AccountService accountService;
    private CardService cardService;

    @Autowired
    public DebinServiceImpl(DebinRepository repository, AccountService accountService, CardService cardService) {
        this.repository = repository;
        this.accountService = accountService;
        this.cardService = cardService;
    }

    @SneakyThrows
    @Override
    public Debin createDebin(Debin debin, String userID) {
        Account account = accountService.getAccountByUser();
        if (!account.getUser_id().equals(userID)) {
            throw new UnauthorizedException("unauthorized access");
        }
        Card card = cardService.getCardByID(debin.getDebitCardNumber(), account.getId());
        if(!card.getType().equalsIgnoreCase(debitCard)){
            throw new DebinException("you need a debit card for debin");
        }
        BigDecimal newBalance = debin.getAmount().add(BigDecimal.valueOf(account.getAvailable_amount()));
        debin.setId(generateId());
        debin.setUserId(userID);
        debin.setDebitCardNumber(Long.valueOf(card.getNumber()));
        debin.setDestinyAccount(account.getCvu());
        accountService.updateBalanceAmount(userID, account.getCvu(), newBalance);
        return repository.save(debin);
    }

    public List<Debin> getAllByDestinyAccount(String destinyAccount) {
        List<Debin> debins = repository.findAllByDestinyAccount(destinyAccount);
        return debins;
    }

    @Override
    public Debin getDebinByID(Long id) {
        Optional<Debin> value = repository.findById(id);
        return value.orElse(null);
    }

    @Override
    public Boolean existsDebin(Long id) {
        return repository.existsById(id);
    }

    private Long generateId() {
        Long id = TransactionsService.buildID();
        Boolean exists = existsDebin(id);
        while (exists) {
            id = TransactionsService.buildID();
            exists = existsDebin(id);
        }
        return id;
    }
}
