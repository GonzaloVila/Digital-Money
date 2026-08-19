package com.digitalmoney.apiusers.internal.domains.inheritance;

import com.digitalmoney.apiusers.internal.domains.UserDAO;
import com.digitalmoney.apiusers.pkg.exceptions.UnprocessableEntityException;
import com.digitalmoney.apiusers.pkg.utils.Utils;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import org.keycloak.representations.idm.UserRepresentation;

import java.util.List;
import java.util.Map;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class User {

    protected String username;
    protected String firstName;
    protected String lastName;
    protected String email;
    protected String phone;
    protected Integer dni;
    protected String password;


    @JsonIgnore
    public String getFullName() {
        return firstName + " " + lastName;
    }

    @JsonIgnore
    public String getMainName() {
        return firstName.split(" ")[0] + " " + lastName.split(" ")[0];
    }

    @SneakyThrows
    public void safeValues(Boolean acceptNull) {
        Boolean validUserName = notNullAndNotBlank(username, 5) ? Utils.digitsAndLetters(username) : acceptNull;
        if (!validUserName) throw new UnprocessableEntityException("username format invalid, just digits and letters and minimum length of 5");
        Boolean validFirstName = notNullAndNotBlank(firstName, 0) ? Utils.digitsAndLetters(firstName) : acceptNull;
        Boolean validLastName = notNullAndNotBlank(lastName, 0) ? Utils.digitsAndLetters(lastName) : acceptNull;
        if (!validFirstName || !validLastName) throw new UnprocessableEntityException("firstname or lastname format invalid, just digits and letters");
        Boolean validEmail = notNullAndNotBlank(email, 0) ? Utils.emailValidation(email) : acceptNull;
        if (!validEmail) throw new UnprocessableEntityException("email format invalid");
        Boolean validPassword = notNullAndNotBlank(password, 0) ? Utils.passwordValidation(password) : acceptNull;
        if (!validPassword) throw new UnprocessableEntityException("password format invalid, must contains at least one digit, one letter and one special char and minimum length of 8");
        Boolean validPhone = notNullAndNotBlank(phone, 0) ? Utils.phoneValidation(phone) : acceptNull;
        if (!validPhone) throw new UnprocessableEntityException("phone format invalid, e.g. +1-555-5555");
    }

    public User mapToUser() {
        UserDAO user = new UserDAO();
        user.setUsername(username);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setDni(dni);
        user.setPhone(phone);
        user.setPassword(password);
        return user;
    }

    public UserDAO dao() {
        return (UserDAO) this;
    }

    public static User toUser(UserRepresentation userRepresentation) {
        UserDAO user = new UserDAO();
        user.setId(userRepresentation.getId());
        user.setUsername(userRepresentation.getUsername());
        user.setFirstName(userRepresentation.getFirstName());
        user.setLastName(userRepresentation.getLastName());
        user.setEmail(userRepresentation.getEmail());
        user.setDni(getAttribute(userRepresentation, "dni", Integer.class));
        user.setPhone(getAttribute(userRepresentation, "phone", String.class));

        return user;
    }

    private static <T> T getAttribute(UserRepresentation userRepresentation, String property, Class<T> type) {
        Map<String, List<String>> attributes = userRepresentation.getAttributes();
        List<String> properties = attributes.get(property);
        String p = properties.get(0);
        return type.cast(Utils.fromStringTo(p, type));
    }

    private Boolean notNullAndNotBlank(Object value, Integer minLen) {
        return value != null && value.toString().length() >= minLen;
    }
}
