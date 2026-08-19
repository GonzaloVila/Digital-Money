package com.digitalmoney.apitransactions.internal.domains.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountRecentDTO {
    @JsonProperty("destinyAccount")
    private String destinyAccount;
    @JsonProperty("transferDate")
    private Date date;
}

