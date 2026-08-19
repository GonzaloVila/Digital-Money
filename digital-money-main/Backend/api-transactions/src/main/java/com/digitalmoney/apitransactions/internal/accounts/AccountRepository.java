package com.digitalmoney.apitransactions.internal.accounts;

import com.digitalmoney.apitransactions.internal.domains.dto.account.AccountBalanceDTO;
import com.digitalmoney.apitransactions.internal.domains.dto.account.AccountDTO;
import com.digitalmoney.apitransactions.internal.domains.dto.account.AccountUserDTO;
import com.digitalmoney.apitransactions.pkg.feign.FeignConfiguration;
import com.digitalmoney.apitransactions.pkg.feign.FeignInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "api-accounts", configuration = {FeignInterceptor.class, FeignConfiguration.class})
public interface AccountRepository {
    @PostMapping(value = "/accounts/id", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    ResponseEntity<AccountDTO> getAccountByID(AccountUserDTO accountUserDTO);

    @PostMapping(value = "/accounts/cvu", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    ResponseEntity<AccountDTO> getAccountByCVU(AccountUserDTO accountUserDTO);

    @PostMapping(value = "/accounts/user", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    ResponseEntity<AccountDTO> getAccountByUser();

    @PutMapping(value = "/accounts/balance", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    ResponseEntity<AccountDTO> updateBalanceAmount(AccountBalanceDTO accountBalanceDTO);
}
