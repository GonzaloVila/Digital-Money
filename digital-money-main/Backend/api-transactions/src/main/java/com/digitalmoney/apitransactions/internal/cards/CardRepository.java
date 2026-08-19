package com.digitalmoney.apitransactions.internal.cards;

import com.digitalmoney.apitransactions.internal.domains.dto.card.CardDTO;
import com.digitalmoney.apitransactions.internal.domains.dto.card.CardUserDTO;
import com.digitalmoney.apitransactions.pkg.feign.FeignConfiguration;
import com.digitalmoney.apitransactions.pkg.feign.FeignInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Repository
@FeignClient(name = "api-cards", configuration = {FeignInterceptor.class, FeignConfiguration.class})
public interface CardRepository {
    @PostMapping (value = "/cards/card", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    ResponseEntity<CardDTO> getCardByID(CardUserDTO cardUserDTO);
}
