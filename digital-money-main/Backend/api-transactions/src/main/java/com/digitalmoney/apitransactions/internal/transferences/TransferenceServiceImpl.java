package com.digitalmoney.apitransactions.internal.transferences;
import com.digitalmoney.apitransactions.internal.accounts.AccountService;
import com.digitalmoney.apitransactions.internal.cards.CardService;
import com.digitalmoney.apitransactions.internal.domains.dto.AccountRecentDTO;
import com.digitalmoney.apitransactions.internal.domains.entity.Transference;
import com.digitalmoney.apitransactions.internal.domains.vo.Account;
import com.digitalmoney.apitransactions.internal.transactions.TransactionsService;
import com.digitalmoney.apitransactions.pkg.exceptions.InsufficientFundsException;
import com.digitalmoney.apitransactions.pkg.exceptions.UnauthorizedException;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Log4j
@Component
public class TransferenceServiceImpl implements TransferenceService {

    private TransferenceRepository transferenceRepository;
    private AccountService accountService;
    private CardService cardService;

    @Autowired
    public TransferenceServiceImpl(TransferenceRepository transferenceRepository, AccountService accountService, CardService cardService) {
        this.transferenceRepository = transferenceRepository;
        this.accountService = accountService;
        this.cardService = cardService;
    }

    @Override
    @SneakyThrows
    public Transference createTransference(Transference transference, String userID) {
        Account account = accountService.getAccountByUser();
        if (!account.getUser_id().equals(userID))
            throw new UnauthorizedException("unauthorized access");
        BigDecimal newBalance = BigDecimal.valueOf(account.getAvailable_amount()).subtract(transference.getAmount());
        if(newBalance.compareTo(BigDecimal.valueOf(0)) < 0)
            throw new InsufficientFundsException("insufficient funds");
        accountService.updateBalanceAmount(userID, account.getCvu(), newBalance);
        transference.setOriginAccount(account.getCvu());
        transference.setId(generateId());
        transference.setUserId(userID);
        return transferenceRepository.save(transference);
    }

    @Override
    public List<Transference> getAllTransferencesByCVU(String CVU) {
        return transferenceRepository.findAllByCVU(CVU).stream().toList();
    }

    @Override
    public Transference getTransferenceByID(Long id) {
        Optional<Transference> value = transferenceRepository.findById(id);
        return value.orElse(null);
    }

    @Override
    public Boolean existsTransference(Long id) {
        return transferenceRepository.existsById(id);
    }

    @Override
    public List<AccountRecentDTO> getRecentAccounts(String userId) {
        List<Transference> transfers = transferenceRepository.findAllByUserId(userId).stream().sorted(Comparator.comparing(Transference::getDate).reversed())
                .collect(Collectors.groupingBy(Transference::getDestinyAccount, LinkedHashMap::new,
                        Collectors.toList()))
                .values().stream()
                .flatMap(values -> values.stream().limit(1))
                .collect(Collectors.toList());

        return transfers.stream()
                .map(account -> new AccountRecentDTO(account.getDestinyAccount(), account.getDate()))
                .limit(5)
                .collect(Collectors.toList());
    }

    private Long generateId() {
        Long id = TransactionsService.buildID();
        Boolean exists = existsTransference(id);
        while (exists) {
            id = TransactionsService.buildID();
            exists = existsTransference(id);
        }
        return id;
    }

}

