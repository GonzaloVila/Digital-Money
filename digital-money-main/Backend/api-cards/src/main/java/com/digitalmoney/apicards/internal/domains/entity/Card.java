package com.digitalmoney.apicards.internal.domains.entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @NotNull(message = "account_id is required.")
    @Column(name="account_id")
    private Long accountId;

    @Column(name="company")
    private String company;

    @NotBlank(message = "number card is required.")
    @Pattern(regexp = "^\\d{15,19}$", flags = { Pattern.Flag.CASE_INSENSITIVE, Pattern.Flag.MULTILINE }, message = "Number card is invalid. It is required 15 or 16 digits with max 19.")
    @Column(name="number")
    private String number;

    @Column(name="date_expired", nullable = false)
    @NotBlank(message = "date_expired is required.")
    @Pattern(regexp="^(0?[1-9]|1[012])-((?:19|20)[0-9][0-9])$",  message = "date_expired, format is MM-yyyy")
    private String dateExpired;

    @NotBlank(message = "cvv is required.")
    @Column(name="cvv")
    @Pattern(regexp = "^\\d{3,4}$", flags = { Pattern.Flag.CASE_INSENSITIVE, Pattern.Flag.MULTILINE }, message = "The code secured is required or 3/4 digits.")
    private String cvv;

    @javax.validation.constraints.NotNull(message= "dni is required.")
    @Column(name="dni")
    private Long dni;

    @Column(name="type")
    private String type;

}
