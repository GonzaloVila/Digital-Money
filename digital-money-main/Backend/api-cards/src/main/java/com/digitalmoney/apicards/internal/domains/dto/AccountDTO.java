package com.digitalmoney.apicards.internal.domains.dto;

import com.digitalmoney.apicards.internal.domains.vo.Account;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountDTO {
    private Integer status;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String message;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Account data;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String trace;
}
