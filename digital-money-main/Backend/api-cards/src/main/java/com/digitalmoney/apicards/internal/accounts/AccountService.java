package com.digitalmoney.apicards.internal.accounts;

import com.digitalmoney.apicards.internal.domains.dto.AccountDTO;
import com.digitalmoney.apicards.internal.domains.dto.AccountUserDTO;
import com.digitalmoney.apicards.internal.domains.vo.Account;
import com.digitalmoney.apicards.internal.domains.web.WebResponse;
import com.digitalmoney.apicards.pkg.exceptions.ResourceNotFoundException;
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

    public Boolean accountExists(Long id) {
        AccountUserDTO accountUserDTO = AccountUserDTO.builder().value(id.toString()).build();
        AccountDTO response = accountRepository.getAccountByID(accountUserDTO).getBody();
        return response.getData() != null;
    }
}
