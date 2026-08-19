package com.digitalmoney.apiusers.internal.accounts;

import com.digitalmoney.apiusers.internal.domains.dto.AccountDTO;
import com.digitalmoney.apiusers.internal.domains.dto.AccountUserDTO;
import com.digitalmoney.apiusers.pkg.feign.FeignConfiguration;
import com.digitalmoney.apiusers.pkg.feign.FeignInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "api-accounts", configuration = {FeignInterceptor.class, FeignConfiguration.class})
public interface AccountRepository {
    @PostMapping("/accounts/create")
    ResponseEntity<AccountDTO> createAccount();

    @PostMapping("/accounts/active")
    ResponseEntity<?> activeAccount(AccountUserDTO accountUserDTO);
}