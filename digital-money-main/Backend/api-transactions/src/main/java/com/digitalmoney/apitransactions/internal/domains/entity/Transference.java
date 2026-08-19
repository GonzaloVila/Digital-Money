package com.digitalmoney.apitransactions.internal.domains.entity;

import com.digitalmoney.apitransactions.internal.domains.TransactionType;
import com.digitalmoney.apitransactions.internal.domains.vo.Transaction;
import javax.persistence.*;
import lombok.*;
import net.minidev.json.annotate.JsonIgnore;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="transferences")
public class Transference {

    @Id
    @Column(name="id")
    private Long id;

    @NotBlank
    @Column
    private String userId;

    @Column(name="origin_account")
    private String originAccount;

    @NotBlank
    @NotNull(message = "required field destinyAccount")
    @Column(name="destiny_account")
    private String destinyAccount;

    @Column(name="date")
    @JsonIgnore
    private Date date;

    @Column(name = "description")
    private String description;

    @Column(name="amount")
    @NotNull(message = "amount to transfer")
    private BigDecimal amount;

    public Transaction mapToTransaction() {
        return new Transaction(
                id,
                originAccount,
                destinyAccount,
                date,
                amount,
                description,
                TransactionType.TRANSFERENCE
        );
    }
}
