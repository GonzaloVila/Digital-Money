package com.digitalmoney.apiusers.internal.domains;

import com.digitalmoney.apiusers.pkg.exceptions.UnprocessableEntityException;
import com.digitalmoney.apiusers.pkg.utils.Utils;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResetPassword {

    private String newPassword;

    @SneakyThrows
    public Boolean validate(Boolean throwException) {
        Boolean validPassword = Utils.passwordValidation(newPassword);
        if (throwException) {
            if (!validPassword) throw new UnprocessableEntityException("password format invalid, must contains at least one digit, one letter and one special char");
        }
        return validPassword;
    }

}
