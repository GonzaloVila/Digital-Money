package com.digitalmoney.apiusers.internal.keycloak;

import com.digitalmoney.apiusers.internal.accounts.AccountService;
import com.digitalmoney.apiusers.internal.domains.Credentials;
import com.digitalmoney.apiusers.internal.domains.inheritance.User;
import com.digitalmoney.apiusers.internal.domains.keycloak.AccessKeyCloak;
import com.digitalmoney.apiusers.internal.domains.web.KeycloakRequest;
import com.digitalmoney.apiusers.pkg.exceptions.*;
import com.digitalmoney.apiusers.pkg.utils.Utils;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import javax.ws.rs.BadRequestException;
import javax.ws.rs.core.Response;
import java.util.*;

@Log4j
@Service
public class KeyCloakService {

    @Value("${digital-money.keycloak.realm}")
    private String realm;

    @Value("${digital-money.keycloak.serverUrl}")
    private String serverUrl;

    @Value("${digital-money.keycloak.clientId}")
    private String clientId;

    @Value("${digital-money.keycloak.clientSecret}")
    private String clientSecret;

    @Value("${digital-money.keycloak.tokenEndpoint}")
    private String GET_TOKEN_URL;

    private Keycloak keycloak;

    private KeyCloakConfiguration keyCloakConfiguration;

    private RestTemplate restTemplate;

    private AccountService accountService;

    @Autowired
    public KeyCloakService(Keycloak keycloak, KeyCloakConfiguration keyCloakConfiguration, RestTemplate restTemplate, AccountService accountService) {
        this.keycloak = keycloak;
        this.keyCloakConfiguration = keyCloakConfiguration;
        this.restTemplate = restTemplate;
        this.accountService = accountService;
    }

    private RealmResource getRealm() {
        return keyCloakConfiguration.getInstance().realm(realm);
    }

    public User createUser(User user) throws Exception {

        UserRepresentation userRepresentation = new UserRepresentation();
        Map<String, List<String>> attributes = new HashMap<>();

        userRepresentation.setUsername(user.getUsername());
        userRepresentation.setFirstName(user.getFirstName());
        userRepresentation.setLastName(user.getLastName());
        userRepresentation.setEmail(user.getEmail());
        userRepresentation.setEmailVerified(false);
        attributes.put("phone", Collections.singletonList(user.getPhone()));
        attributes.put("dni", Collections.singletonList(String.valueOf(user.getDni())));
        userRepresentation.setAttributes(attributes);
        userRepresentation.setEnabled(true);
        userRepresentation.setCredentials(Collections.singletonList(newCredential(user.getPassword())));

        Response response = getRealm().users().create(userRepresentation);

        if (response.getStatus() == 409) {
            throw new ResourceAlreadyExistsException("username or email already used");
        }
        if (response.getStatus() >= 400) {
            throw new InternalServerException("Internal error has occurred, please try later");
        }

        userRepresentation.setId(CreatedResponseUtil.getCreatedId(response));
        User userSaved = User.toUser(userRepresentation);
        userSaved.dao().setToken(impersonateToken(userSaved.dao().getId()));

        return userSaved;
    }

    @SneakyThrows
    private void createAccount(String userId) {
        try {
            accountService.createAccount();
        } catch (Exception e) {
            log.error(e.getMessage());
            getRealm().users().delete(userId);
            throw new InternalServerException("Can create account for user " + userId);
        }
        try {
            accountService.activeAccount(userId);
        } catch (Exception e) {
            log.error("Can active account for user " + userId);
        }
    }

    @SneakyThrows
    public Credentials login(String user, String password) {
        ResponseEntity<String> response = KeycloakRequest.builder()
                .url(GET_TOKEN_URL)
                .method(HttpMethod.POST)
                .addParam("username", user)
                .addParam("password", password)
                .addParam("grant_type", "password")
                .addParam("client_id", clientId)
                .addParam("client_secret", clientSecret)
                .exchange(restTemplate, String.class);
        if (response.getStatusCode() == HttpStatus.UNAUTHORIZED) {
            throw new UnauthorizedException("Incorrect username or password");
        }
        if (response.getStatusCode() == HttpStatus.BAD_REQUEST) {
            throw new PendingActionsException("Your account is no active yet, check your email and try again");
        }
        if (response.getStatusCodeValue() >= HttpStatus.BAD_REQUEST.value()) {
            throw new KeycloakServiceException(response.getBody());
        }
        AccessKeyCloak accessKeyCloak = Utils.fromJSON(response.getBody(), AccessKeyCloak.class);
        if (accessKeyCloak.getAccessToken() == null) {
            throw new PendingActionsException("Your account is no active yet, check your email and try again");
        }
        return new Credentials(accessKeyCloak.getAccessToken(), accessKeyCloak.getRefreshToken());
    }

    @SneakyThrows
    public void logout(String userId) {
        getRealm().users().get(userId).logout();
    }

    @SneakyThrows
    public User updateDataUser(String userId, User user) {
        UserResource userResource = getRealm().users().get(userId);
        UserRepresentation userRepresentationUpdated = updateUserRepresentation(userResource.toRepresentation(), user);
        try {
            getRealm().users().get(userId).update(userRepresentationUpdated);
            return User.toUser(userRepresentationUpdated);
        } catch (Exception e) {
            throw new ResourceAlreadyExistsException("username or email already used");
        }
    }

    public User findUserByUsername(String username) {
        List<UserRepresentation> usersRepresentation = getRealm().users().search(username, true);
        if (usersRepresentation.size() >= 1) {
            return User.toUser(usersRepresentation.get(0));
        }
        return null;
    }

    public void resetPassword(String newPassword, String userId) {
        UserResource userResource = getRealm().users().get(userId);
        CredentialRepresentation credential = newCredential(newPassword);
        userResource.resetPassword(credential);
        userResource.logout();
    }

    public void verifyEmail(String userId) {
        UserResource userResource = getRealm().users().get(userId);
        UserRepresentation userRepresentation = userResource.toRepresentation();
        userRepresentation.getRequiredActions().clear();
        userRepresentation.setEmailVerified(true);
        userResource.update(userRepresentation);
        userResource.logout();
        createAccount(userId);
    }

    @SneakyThrows
    public String impersonateToken(String userId) {
        ResponseEntity<AccessKeyCloak> response = KeycloakRequest.builder()
                .url(GET_TOKEN_URL)
                .method(HttpMethod.POST)
                .addParam("client_id", clientId)
                .addParam("client_secret", clientSecret)
                .addParam("grant_type", "urn:ietf:params:oauth:grant-type:token-exchange")
                .addParam("subject_token", keyCloakConfiguration.getInstance().tokenManager().getAccessTokenString())
                .addParam("requested_token_type", "urn:ietf:params:oauth:token-type:access_token")
                .addParam("requested_subject", userId)
                .exchange(restTemplate, AccessKeyCloak.class);
        return response.getBody().getAccessToken();
    }

    private UserRepresentation updateUserRepresentation(UserRepresentation userRepresentation, User user) {
        if (user.getUsername() != null) userRepresentation.setUsername(user.getUsername());
        if (user.getFirstName() != null) userRepresentation.setFirstName(user.getFirstName());
        if (user.getLastName() != null) userRepresentation.setLastName(user.getLastName());
        if (user.getEmail() != null) userRepresentation.setEmail(user.getEmail());
        if (user.getPassword() != null) userRepresentation.setCredentials(Collections.singletonList(newCredential(user.getPassword())));
        if (user.getPhone() != null) userRepresentation.getAttributes().put("phone", Collections.singletonList(user.getPhone()));
        if (user.getDni() != null) userRepresentation.getAttributes().put("dni", Collections.singletonList(String.valueOf(user.getDni())));
        return userRepresentation;
    }

    private CredentialRepresentation newCredential(String password) {
        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setTemporary(false);
        credential.setType("password");
        credential.setValue(password);
        return credential;
    }

}
