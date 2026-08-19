package com.digitalmoney.apiusers.internal.users;

import com.digitalmoney.apiusers.internal.domains.UserDAO;

public interface UserRepository {

    UserDAO findUserById(String id);

}
