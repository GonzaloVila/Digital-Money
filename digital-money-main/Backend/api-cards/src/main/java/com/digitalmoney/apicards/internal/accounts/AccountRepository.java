package com.digitalmoney.apicards.internal.accounts;

import com.digitalmoney.apicards.internal.domains.dto.AccountDTO;
import com.digitalmoney.apicards.internal.domains.dto.AccountUserDTO;
import com.digitalmoney.apicards.pkg.feign.FeignConfiguration;
import com.digitalmoney.apicards.pkg.feign.FeignInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "api-accounts", configuration = {FeignInterceptor.class, FeignConfiguration.class})
public interface AccountRepository {
    @PostMapping(value = "/accounts/id", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    ResponseEntity<AccountDTO> getAccountByID(AccountUserDTO accountUserDTO);

    @PostMapping(value = "/accounts/user", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    ResponseEntity<AccountDTO> getAccountByUser();
}
