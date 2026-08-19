package com.digitalmoney.apitransactions.internal.domains.dto;

import com.digitalmoney.apitransactions.internal.domains.entity.Transference;
import com.digitalmoney.apitransactions.pkg.Utils.Utils;
import com.digitalmoney.apitransactions.pkg.exceptions.UnprocessableEntityException;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransferenceDTO {

    @NotNull(message = "required field destiny_account")
    @JsonProperty("destiny_account")
    private String destinyAccount;

    private String description;

    @NotNull(message = "required field amount")
    private BigDecimal amount;

    @SneakyThrows
    public void safeValues() {
        Boolean validDestinyAccount = Utils.digitsValidation(destinyAccount);
        if (!validDestinyAccount) throw new UnprocessableEntityException("account_destiny format invalid, just digits");
        Boolean validDescription = Utils.notStrangeChars(description);
        if (!validDescription) throw new UnprocessableEntityException("descriptions format invalid, just digits or letters");
        Boolean validAmount = amount.compareTo(BigDecimal.valueOf(0)) > 0;
        if (!validAmount) throw new UnprocessableEntityException("amount must greater than 0");
    }

    public Transference toTransference() {
        return Transference.builder()
                .originAccount("")
                .destinyAccount(destinyAccount)
                .date(new Date())
                .description(description)
                .amount(amount)
                .build();
    }
}
