package com.digitalmoney.apitransactions.internal.domains.entity;

import com.digitalmoney.apitransactions.internal.domains.TransactionType;
import com.digitalmoney.apitransactions.internal.domains.vo.Transaction;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.minidev.json.annotate.JsonIgnore;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "debins")
public class Debin {

    @Id
    @Column(name = "id")
    @JsonIgnore
    private Long id;

    @Column
    private String userId;

    @NotNull(message = "required field debitCardNumber")
    @Column(name = "debit_card_number")
    private Long debitCardNumber;

    @JsonIgnore
    @Column(name = "destiny_account")
    private String destinyAccount;

    @Column(name = "date")
    @JsonIgnore
    private Date date;

    @Column(name = "description")
    private String description;

    @NotNull(message = "required field amount")
    @Column(name = "amount")
    private BigDecimal amount;

    public Transaction mapToTransaction() {
        return new Transaction(
            id,
            debitCardNumber.toString(),
            destinyAccount,
            date,
            amount,
            description,
            TransactionType.DEBIN
        );
    }

}
