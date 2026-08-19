package com.digitalmoney.apicards.internal.domains.dto;

import com.digitalmoney.apicards.internal.domains.entity.Card;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardDTO {

    @JsonProperty("card_id")
    @NotNull(message = "card_id is required")
    private Long card_id;

    @Pattern(regexp = "^\\d{15,19}$", flags = { Pattern.Flag.CASE_INSENSITIVE, Pattern.Flag.MULTILINE }, message = "Number card is invalid. It is required 15 or 16 digits with max 19.")
    private String number;

    @JsonProperty("date_expired")
    @Pattern(regexp="^(0?[1-9]|1[012])-((?:19|20)[0-9][0-9])$",  message = "date_expired, format is MM-yyyy")
    private String date_expired;

    @Pattern(regexp = "^\\d{3,4}$", flags = { Pattern.Flag.CASE_INSENSITIVE, Pattern.Flag.MULTILINE }, message = "The code secured is required or 3/4 digits.")
    private String cvv;

    private Long dni;

    public Card mapToCard() {
        return Card.builder()
                .id(card_id)
                .accountId(0L)
                .company("")
                .number(number)
                .dateExpired(date_expired)
                .cvv(cvv)
                .dni(dni)
                .type("")
                .build();
    }

}
