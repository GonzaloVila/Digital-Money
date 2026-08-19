package com.digitalmoney.apitransactions.internal.domains.dto.card;

import com.digitalmoney.apitransactions.internal.domains.vo.Card;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardDTO {
    private Integer status;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String message;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Card data;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String trace;
}
