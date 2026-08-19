package com.digitalmoney.apitransactions.internal.transactions;

import com.digitalmoney.apitransactions.internal.accounts.AccountService;
import com.digitalmoney.apitransactions.internal.debin.DebinService;
import com.digitalmoney.apitransactions.internal.domains.entity.Debin;
import com.digitalmoney.apitransactions.internal.domains.entity.Transference;
import com.digitalmoney.apitransactions.internal.domains.vo.Account;
import com.digitalmoney.apitransactions.internal.domains.vo.Transaction;
import com.digitalmoney.apitransactions.internal.transferences.TransferenceService;
import com.digitalmoney.apitransactions.pkg.exceptions.ResourceNotFoundException;
import com.digitalmoney.apitransactions.pkg.exceptions.UnauthorizedException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Service
public class TransactionServiceImpl implements TransactionsService {

    private AccountService accountService;
    private DebinService debinService;
    private TransferenceService transferenceService;

    @Autowired
    public TransactionServiceImpl(AccountService accountService, DebinService debinService, TransferenceService transferenceService) {
        this.accountService = accountService;
        this.debinService = debinService;
        this.transferenceService = transferenceService;
    }

    @SneakyThrows
    @Override
    public List<Transaction> getTransactions(Integer limit) {
        Account account = accountService.getAccountByUser();
        List<Transaction> transactions = new ArrayList<>();
        List<Debin> debins = debinService.getAllByDestinyAccount(account.getCvu());
        List<Transference> transferences = transferenceService.getAllTransferencesByCVU(account.getCvu());
        transactions.addAll(transferences.stream().map(Transference::mapToTransaction).toList());
        transactions.addAll(debins.stream().map(Debin::mapToTransaction).toList());
        if (limit > 0) {
            List<Transaction> transactionsLimited = transactions.stream().limit(limit).toList();
            return transactionsLimited.stream().sorted(Comparator.comparing(Transaction::getDate).reversed()).toList();
        }
        return transactions.stream().sorted(Comparator.comparing(Transaction::getDate).reversed()).toList();
    }

    @Override
    @SneakyThrows
    public List<Transaction> getTransferences(Integer limit) {
        Account account = accountService.getAccountByUser();
        List<Transference> transferencesSaved = transferenceService.getAllTransferencesByCVU(account.getCvu());
        List<Transaction> transferences = transferencesSaved.stream().map(Transference::mapToTransaction).toList();
        if (limit > 0) {
            List<Transaction> transferencesLimited = transferences.stream().limit(limit).toList();
            return transferencesLimited.stream().sorted(Comparator.comparing(Transaction::getDate).reversed()).toList();
        }
        return transferences.stream().sorted(Comparator.comparing(Transaction::getDate).reversed()).toList();
    }

    @Override
    @SneakyThrows
    public Transaction getTransactionUserById(String userID, Long transactionID) {
        Account account = accountService.getAccountByUser();
        Transference transference = transferenceService.getTransferenceByID(transactionID);
        Debin debin = debinService.getDebinByID(transactionID);
        if (transference != null &&
                (Objects.equals(account.getCvu(), transference.getOriginAccount()) ||
                        Objects.equals(account.getCvu(), transference.getDestinyAccount()))) {
            return transference.mapToTransaction();
        }
        if (debin != null &&
                (Objects.equals(account.getCvu(), debin.getDestinyAccount()))) {
            return debin.mapToTransaction();
        }
        throw new ResourceNotFoundException("transaction not exists");
    }
}
