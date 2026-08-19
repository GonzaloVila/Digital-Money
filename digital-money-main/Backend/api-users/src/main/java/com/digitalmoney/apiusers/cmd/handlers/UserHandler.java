package com.digitalmoney.apiusers.cmd.handlers;

import com.digitalmoney.apiusers.internal.domains.Credentials;
import com.digitalmoney.apiusers.internal.domains.Login;
import com.digitalmoney.apiusers.internal.domains.ResetPassword;
import com.digitalmoney.apiusers.internal.domains.dto.UserCreateDTO;
import com.digitalmoney.apiusers.internal.domains.dto.UserUpdateDTO;
import com.digitalmoney.apiusers.internal.domains.inheritance.User;
import com.digitalmoney.apiusers.internal.domains.web.WebResponse;
import com.digitalmoney.apiusers.internal.users.UserService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
@Validated
public class UserHandler {

    private UserService userService;

    @Autowired
    public UserHandler(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/health")
    public ResponseEntity<?> healthCheckUserHandler() {
        return WebResponse.ok("API-USERS /users is working and healthy");
    }

    @PostMapping("/sign-up")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserCreateDTO userDTO) throws Exception {
        userDTO.safeValues(false);
        User user = userService.createUser(userDTO.mapToUser());
        return WebResponse.ok(user);
    }

    @SneakyThrows
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Login login) {
        Credentials credentials = userService.login(login.getUser(), login.getPassword());
        return WebResponse.ok(credentials);
    }

    @SneakyThrows
    @PostMapping("/logout")
    public ResponseEntity<?> logoutUser() {
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        userService.logout(userId);
        return WebResponse.ok("User logout successful");
    }

    @SneakyThrows
    @GetMapping("/verify-email")
    public ResponseEntity<?> verifyEmailUser() {
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        userService.verifyEmail(userId);
        return WebResponse.ok("Your user email has been verified, now you can login in Digital Money");
    }

    @SneakyThrows
    @GetMapping("/forgot-password")
    public ResponseEntity<?> forgotPasswordUser(@RequestParam String username) {
        userService.forgotPassword(username);
        return WebResponse.ok("A message was sent to email registered for " + username);
    }

    @SneakyThrows
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPaswordUser(@RequestBody ResetPassword resetPassword) {
        resetPassword.validate(true);
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        userService.resetPassword(resetPassword.getNewPassword(), userId);
        return WebResponse.ok("Password changed");
    }

    @SneakyThrows
    @PutMapping("/update")
    public ResponseEntity<?> updateDataUser(@RequestBody UserUpdateDTO userDTO) {
        userDTO.safeValues(true);
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.updateDataUser(userId, userDTO.mapToUser());
        return WebResponse.ok(user);
    }

}
