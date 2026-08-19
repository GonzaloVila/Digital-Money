package com.digitalmoney.apitransactions.internal.domains.dto;

import com.digitalmoney.apitransactions.internal.domains.entity.Debin;
import com.digitalmoney.apitransactions.pkg.Utils.Utils;
import com.digitalmoney.apitransactions.pkg.exceptions.UnprocessableEntityException;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DebinDTO {

    @JsonProperty("debit_card_id")
    private Long debitCardId;

    private String description;

    @NotNull(message = "required field amount")
    private BigDecimal amount;

    @SneakyThrows
    public void safeValues() {
        Boolean validDescription = Utils.notStrangeChars(description);
        if (!validDescription) throw new UnprocessableEntityException("descriptions format invalid, just digits or letters");
        Boolean validAmount = amount.compareTo(BigDecimal.valueOf(0)) > 0;
        if (!validAmount) throw new UnprocessableEntityException("amount must greater than 0");
    }

    public Debin toDebin() {
        return Debin.builder()
                .debitCardNumber(debitCardId)
                .destinyAccount("")
                .date(new Date())
                .description(description)
                .amount(amount)
                .build();
    }

}
