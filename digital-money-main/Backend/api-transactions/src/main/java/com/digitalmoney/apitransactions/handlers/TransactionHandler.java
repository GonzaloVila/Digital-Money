package com.digitalmoney.apitransactions.handlers;

import com.digitalmoney.apitransactions.internal.debin.DebinService;
import com.digitalmoney.apitransactions.internal.domains.dto.DebinDTO;
import com.digitalmoney.apitransactions.internal.domains.dto.TransactionFindDTO;
import com.digitalmoney.apitransactions.internal.domains.dto.TransferenceDTO;
import com.digitalmoney.apitransactions.internal.domains.dto.AccountRecentDTO;
import com.digitalmoney.apitransactions.internal.domains.entity.Debin;
import com.digitalmoney.apitransactions.internal.domains.entity.Transference;
import com.digitalmoney.apitransactions.internal.domains.vo.Transaction;
import com.digitalmoney.apitransactions.internal.domains.web.WebResponse;
import com.digitalmoney.apitransactions.internal.transactions.TransactionsService;
import com.digitalmoney.apitransactions.internal.transferences.TransferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/transactions")
@CrossOrigin("*")
public class TransactionHandler {

    private TransferenceService transferenceService;
    private TransactionsService transactionsService;
    private DebinService debinService;

    @Autowired
    public TransactionHandler(TransferenceService transferenceService, TransactionsService transactionsService, DebinService debinService) {
        this.transferenceService = transferenceService;
        this.transactionsService = transactionsService;
        this.debinService = debinService;
    }

    @GetMapping("/health")
    public ResponseEntity<?> healthCheckTransactionsHandler() {
        return WebResponse.ok("API-TRANSACTIONS /transactions is working and healthy");
    }

    @PostMapping("/transference")
    public ResponseEntity<?> createTransference(@Valid @RequestBody TransferenceDTO transferenceDTO){
        transferenceDTO.safeValues();
        String userID = SecurityContextHolder.getContext().getAuthentication().getName();
        Transference transfer = transferenceService.createTransference(transferenceDTO.toTransference(), userID);
        return WebResponse.ok(HttpStatus.OK, transfer);
    }

    @PostMapping("/debin")
    public ResponseEntity<?> createDebin(@Valid @RequestBody DebinDTO debinDTO){
        debinDTO.safeValues();
        String userID = SecurityContextHolder.getContext().getAuthentication().getName();
        Debin newDebin = debinService.createDebin(debinDTO.toDebin(), userID);
        return WebResponse.ok(HttpStatus.OK, newDebin);
    }

    @PostMapping()
    public ResponseEntity<?> getAllTransactions(@RequestParam Optional<Integer> limit){
        Integer limitValue = limit.orElse(0);
        Integer maxLimit = limitValue.compareTo(10) > 0 ? 10 : limitValue;
        List<Transaction> transactions = transactionsService.getTransactions(maxLimit);
        return WebResponse.ok(HttpStatus.OK,transactions);
    }

    @PostMapping("/transferences")
    public ResponseEntity<?> getTransferences(@RequestParam Optional<Integer> limit){
        Integer limitValue = limit.orElse(0);
        Integer maxLimit = limitValue.compareTo(10) > 0 ? 10 : limitValue;
        List<Transaction> transactions = transactionsService.getTransferences(maxLimit);
        return WebResponse.ok(HttpStatus.OK,transactions);
    }

    @PostMapping("/transaction/id")
    public ResponseEntity<?> getTransactionById(@Valid TransactionFindDTO transactionFindDTO){
        String userID = SecurityContextHolder.getContext().getAuthentication().getName();
        Transaction transaction = transactionsService.getTransactionUserById(userID, Long.valueOf(transactionFindDTO.getValue()));
        return WebResponse.ok(HttpStatus.OK, transaction);
    }

    /**
     * issue32:
     * retorna las últimas 5 cuentas a las que transferí dinero
     * @See #getRecentAccounts() */
    @PostMapping("/transferences/accounts")
    public ResponseEntity<?> getRecentAccounts(){
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        List<AccountRecentDTO> accounts = transferenceService.getRecentAccounts(userId);
        return WebResponse.ok(HttpStatus.OK,accounts);
    }


}