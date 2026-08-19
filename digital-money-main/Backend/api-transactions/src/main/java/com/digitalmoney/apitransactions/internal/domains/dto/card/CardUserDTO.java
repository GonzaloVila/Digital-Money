package com.digitalmoney.apitransactions.internal.domains.dto.card;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardUserDTO {

    private Long card_id;
    private Long account_id;

}
