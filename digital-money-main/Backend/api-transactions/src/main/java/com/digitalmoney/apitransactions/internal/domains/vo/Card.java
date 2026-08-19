package com.digitalmoney.apitransactions.internal.domains.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Card {
    private Long id;
    private Long accountId;
    private String company;
    private String number;
    private String date_expired;
    private String cvv;
    private Long dni;
    private String type;
}
