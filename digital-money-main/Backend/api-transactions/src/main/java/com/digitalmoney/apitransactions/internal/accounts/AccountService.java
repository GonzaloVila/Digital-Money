package com.digitalmoney.apitransactions.internal.accounts;

import com.digitalmoney.apitransactions.internal.domains.dto.account.AccountBalanceDTO;
import com.digitalmoney.apitransactions.internal.domains.dto.account.AccountDTO;
import com.digitalmoney.apitransactions.internal.domains.dto.account.AccountUserDTO;
import com.digitalmoney.apitransactions.internal.domains.vo.Account;
import com.digitalmoney.apitransactions.pkg.exceptions.ResourceNotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService {

    private AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @SneakyThrows
    public Account getAccountByCVU(String cvu) {
        AccountUserDTO accountUserDTO = AccountUserDTO.builder().value(cvu).build();
        AccountDTO response = accountRepository.getAccountByCVU(accountUserDTO).getBody();
        if (response.getData() == null) {
            throw new ResourceNotFoundException("account does not exists");
        }
        return response.getData();
    }

    @SneakyThrows
    public Account getAccountById(Long id) {
        AccountUserDTO accountUserDTO = AccountUserDTO.builder().value(id.toString()).build();
        try {
            AccountDTO response = accountRepository.getAccountByID(accountUserDTO).getBody();
            if (response.getData() == null) {
                throw new ResourceNotFoundException("account does not exists");
            }
            return response.getData();
        } catch (Exception e) {
            throw new ResourceNotFoundException("account does not exists");
        }
    }

    @SneakyThrows
    public Account getAccountByUser() {
        try {
            AccountDTO response = accountRepository.getAccountByUser().getBody();
            if (response.getData() == null) {
                throw new ResourceNotFoundException("account does not exists");
            }
            return response.getData();
        } catch (Exception e) {
            throw new ResourceNotFoundException("account does not exists");
        }
    }

    @SneakyThrows
    public Account updateBalanceAmount(String userID, String CVU, BigDecimal amount) {
        AccountBalanceDTO accountBalanceDTO = AccountBalanceDTO.builder().user_id(userID).account_cvu(CVU).amount(amount).build();
        AccountDTO response = accountRepository.updateBalanceAmount(accountBalanceDTO).getBody();
        if (response.getData() == null) {
            throw new ResourceNotFoundException("account does not exists");
        }
        return response.getData();
    }

    public Boolean accountExists(Long accountId) {
        AccountUserDTO accountUserDTO = AccountUserDTO.builder().value(accountId.toString()).build();
        AccountDTO response = accountRepository.getAccountByID(accountUserDTO).getBody();
        return response.getData() != null;
    }
}
