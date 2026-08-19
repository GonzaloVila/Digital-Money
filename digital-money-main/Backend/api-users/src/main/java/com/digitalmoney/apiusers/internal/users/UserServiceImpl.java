package com.digitalmoney.apiusers.internal.users;

import com.digitalmoney.apiusers.internal.domains.Credentials;
import com.digitalmoney.apiusers.internal.domains.inheritance.User;
import com.digitalmoney.apiusers.internal.email.EmailService;
import com.digitalmoney.apiusers.internal.keycloak.KeyCloakService;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;

import java.util.concurrent.CompletableFuture;

@Service
@Log4j
public class UserServiceImpl implements UserService {

    private KeyCloakService keyCloakService;

    private EmailService emailService;

    @Autowired
    public UserServiceImpl(KeyCloakService keyCloakService, EmailService emailService) {
        this.keyCloakService = keyCloakService;
        this.emailService = emailService;
    }

    @Override
    public User createUser(User user) throws Exception {
        User u = keyCloakService.createUser(user);
        CompletableFuture.runAsync(() -> sendVerifyAccoutEmail(u));
        return u;
    }

    @SneakyThrows
    @Override
    public Credentials login(String email, String password) {
        return keyCloakService.login(email, password);
    }

    @SneakyThrows
    @Override
    public void logout(String userId) {
        keyCloakService.logout(userId);
    }

    @SneakyThrows
    @Override
    public void verifyEmail(String userId) {
        keyCloakService.verifyEmail(userId);
    }

    @SneakyThrows
    @Override
    public void forgotPassword(String username) {
        User user = keyCloakService.findUserByUsername(username);
        if (user != null) {
            user.dao().setToken(keyCloakService.impersonateToken(user.dao().getId()));
            CompletableFuture.runAsync(() -> sendRestPasswordEmail(user));
        }
    }

    @SneakyThrows
    @Override
    public void resetPassword(String newPassword, String userId) {
        keyCloakService.resetPassword(newPassword, userId);
    }

    @SneakyThrows
    @Override
    public User updateDataUser(String userId, User user) {
        return keyCloakService.updateDataUser(userId, user);
    }

    @SneakyThrows
    private void sendVerifyAccoutEmail(User user) {
        Context context = new Context();
        context.setVariable("username", user.getMainName());
        context.setVariable("link_activation", String.format("http://localhost:9091/users/verify-email?token=%s", user.dao().getToken()) );
        emailService.sendHtmlMail(user.getEmail(), "Activa tu cuenta Digital Money", "verify-email", context);
        log.info("email to verify account was sent to " + user.getEmail());
    }

    @SneakyThrows
    private void sendRestPasswordEmail(User user) {
        Context context = new Context();
        context.setVariable("link_recover", String.format("http://localhost:9091/users/reset-password?token=%s", user.dao().getToken()) );
        context.setVariable("link_report", "");
        emailService.sendHtmlMail(user.getEmail(), "Recupera tu cuenta Digital Money", "reset-password-email", context);
        log.info("email to reset password was sent to " + user.getEmail());
    }
}
