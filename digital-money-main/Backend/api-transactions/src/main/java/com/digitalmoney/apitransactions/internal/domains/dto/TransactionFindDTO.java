package com.digitalmoney.apitransactions.internal.domains.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionFindDTO {
    @NotNull(message = "value is required")
    private String value;
}
