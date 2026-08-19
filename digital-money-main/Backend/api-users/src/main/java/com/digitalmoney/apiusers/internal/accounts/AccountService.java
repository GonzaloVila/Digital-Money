package com.digitalmoney.apiusers.internal.accounts;

import com.digitalmoney.apiusers.internal.domains.Account;
import com.digitalmoney.apiusers.internal.domains.dto.AccountDTO;
import com.digitalmoney.apiusers.internal.domains.dto.AccountUserDTO;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @SneakyThrows
    public Account createAccount() {
        AccountDTO accountDTO = accountRepository.createAccount().getBody();
        return accountDTO.getData();
    }

    @SneakyThrows
    public void activeAccount(String userID) {
        AccountUserDTO accountUserDTO = AccountUserDTO.builder().value(userID).build();
        accountRepository.activeAccount(accountUserDTO);
    }
}
