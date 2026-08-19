package com.digitalmoney.apicards.clients;

import com.digitalmoney.apicards.internal.domains.dto.BinListResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "binlist", url="https://lookup.binlist.net/")
public interface BinListClient {
    @GetMapping("/{number}")
    ResponseEntity<BinListResponse> getInfo(@PathVariable String number);
}
