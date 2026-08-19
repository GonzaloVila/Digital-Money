package com.digitalmoney.apiusers.internal.domains;

import com.digitalmoney.apiusers.internal.domains.inheritance.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDAO extends User {

    @JsonIgnore
    private String id;

    @JsonIgnore
    private String token;

    @JsonIgnore
    private String password;

}

