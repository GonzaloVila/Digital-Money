package com.digitalmoney.apiusers.internal.domains;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.sun.istack.NotNull;
import lombok.*;
import org.keycloak.representations.idm.UserRepresentation;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @NotNull
    @NotBlank
    private String name;

    @NotNull
    @NotBlank
    private String lastName;

    @NotNull
    @NotBlank
    @Email(message = "Format error on email")
    private String email;

    @NotNull
    @NotBlank
    private int dni;

    @NotNull
    @NotBlank
    private int phone;

    private String alias;
    private String cvu;

    @NotNull
    @NotBlank
    @Size(min = 6, message = "Password must have more than 6 characters")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String password;

    static public String getAttribute(UserRepresentation userRepresentation, String property) {
        Map<String, List<String>> attributes = userRepresentation.getAttributes();
        List<String> properties = attributes.get(property);
        return properties.get(0);
    }

    public static User toUser(UserRepresentation userRepresentation) throws Exception {
        User user = new User();
        user.setName(userRepresentation.getUsername());
        user.setLastName(userRepresentation.getLastName());
        user.setEmail(userRepresentation.getEmail());
        user.setDni(Integer.parseInt(getAttribute(userRepresentation, "dni")));
        user.setPhone(Integer.parseInt(getAttribute(userRepresentation, "phone")));
        user.setCvu(getAttribute(userRepresentation, "cvu"));
        user.setAlias(getAttribute(userRepresentation, "alias"));

        return user;
    }

}

