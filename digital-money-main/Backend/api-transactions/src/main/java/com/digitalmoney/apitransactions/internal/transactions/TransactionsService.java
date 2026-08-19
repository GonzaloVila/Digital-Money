package com.digitalmoney.apitransactions.internal.transactions;

import com.digitalmoney.apitransactions.internal.domains.vo.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface TransactionsService {
    List<Transaction> getTransactions(Integer limit);
    List<Transaction> getTransferences(Integer limit);
    Transaction getTransactionUserById(String userID, Long transactionID);

    static Long buildID() {
        UUID uuid = UUID.randomUUID();
        return Math.abs(uuid.getMostSignificantBits());
    }
}
