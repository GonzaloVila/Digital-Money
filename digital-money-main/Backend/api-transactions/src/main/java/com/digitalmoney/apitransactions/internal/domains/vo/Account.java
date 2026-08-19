package com.digitalmoney.apitransactions.internal.domains.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private Long id;
    private String alias;
    private String cvu;
    private Double available_amount;
    private String user_id;
}
