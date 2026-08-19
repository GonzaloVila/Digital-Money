package com.digitalmoney.apicards.internal.domains.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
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
    @JsonProperty("available_amount")
    private Double available_amount;
    @JsonProperty("user_id")
    private String user_id;
}
