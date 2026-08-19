package com.digitalmoney.apitransactions.internal.domains.dto.account;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountBalanceDTO {
    private String user_id;
    private String account_cvu;
    private BigDecimal amount;
}
