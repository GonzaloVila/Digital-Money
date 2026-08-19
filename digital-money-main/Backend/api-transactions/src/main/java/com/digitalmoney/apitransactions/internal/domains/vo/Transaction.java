package com.digitalmoney.apitransactions.internal.domains.vo;

import com.digitalmoney.apitransactions.internal.domains.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
    private Long id;
    private String origin;
    private String destiny;
    private Date date;
    private BigDecimal amount;
    private String description;
    private TransactionType type;
}
