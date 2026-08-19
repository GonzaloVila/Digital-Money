package com.digitalmoney.apiusers.internal.users;

import com.digitalmoney.apiusers.internal.domains.Credentials;
import com.digitalmoney.apiusers.internal.domains.inheritance.User;

import java.util.Map;

public interface UserService {
    User createUser(User user) throws Exception;
    Credentials login(String email, String password);
    void logout(String userId) throws Exception;
    void verifyEmail(String userId);
    void forgotPassword(String username);
    void resetPassword(String newPassword, String userId);
    User updateDataUser(String userId, User user);
}