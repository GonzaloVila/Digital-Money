package com.digitalmoney.apiusers;

import com.digitalmoney.apiusers.internal.domains.Login;
import com.digitalmoney.apiusers.internal.domains.dto.UserCreateDTO;
import com.digitalmoney.apiusers.internal.domains.dto.UserUpdateDTO;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import static io.restassured.RestAssured.given;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@TestPropertySource(properties = "server.port=9001")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ApiUsersApplicationTests {
    private static final String BASE_URI =  "http://localhost:9001/";
    private static Response response;
    private static String token;
    @BeforeEach
    public void configuration() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.basePath = "users";
    }

    @Test
    @Tag("Smoke")
    @DisplayName("Test sign-up user")
    @Order(1)
    public void testRegistroUsuario() {
        UserCreateDTO user = new UserCreateDTO();
        user.setUsername("UserTest4");
        user.setFirstName("nombreTest3");
        user.setLastName("apellidoTest3");
        user.setEmail("test@digitalmoney.com");
        user.setPhone("+57-2234-34556");
        user.setDni(123455661);
        user.setPassword("prueba123*");

        response = given()
                .contentType("application/json")
                .body(user)
                .when().post("/sign-up");

       Assertions.assertEquals(200, response.getStatusCode());
    }


    @Test
    @Tag("Smoke")
    @DisplayName("Test login user")
    @Order(2)
    public void testLoginUsuario(){
        Login user = Login.builder()
                .user("testuser@digitalmoney.com")
                .password("testuser").build();

       response = given()
                .body(user)
               .contentType(ContentType.JSON)
                .when().post("/login");

       // token = response.body().jsonPath().getJsonObject("data");
        Assertions.assertEquals(200, response.getStatusCode());
    }

    @Test
    @Tag("Smoke")
    @DisplayName("Test logout user")
    @Order(3)
    public void testLogoutUser(){
        System.out.println("imprime token" + token);
        response = given()
                .header("Authorization", "Bearer .eyJleHAiOjE2NjkzMTY3MjksImlhdCI6MTY2OTMxNDkyOSwianRpIjoiZjZhZTUxMGYtMWFkMS00NjUzLWJiNDItOTJmNjczNGY1MjBjIiwiaXNzIjoiaHR0cHM6Ly9hdXRoLmRpZ2l0YWxtb25leS5jbGljay9yZWFsbXMvdXNlcnMiLCJhdWQiOiJhY2NvdW50Iiwic3ViIjoiMzQ4NjlkMWUtNGYxNy00NzYwLWFhYmItZmVkZWFjMzI2NWI3IiwidHlwIjoiQmVhcmVyIiwiYXpwIjoiYXBpLXVzZXJzIiwic2Vzc2lvbl9zdGF0ZSI6IjUwNzcxZWNhLTg2YjYtNDU0MC1hMzRhLTdkMjBhM2YwOTk3ZCIsImFjciI6IjEiLCJyZWFsbV9hY2Nlc3MiOnsicm9sZXMiOlsib2ZmbGluZV9hY2Nlc3MiLCJ1bWFfYXV0aG9yaXphdGlvbiIsImRlZmF1bHQtcm9sZXMtdXNlcnMiXX0sInJlc291cmNlX2FjY2VzcyI6eyJhY2NvdW50Ijp7InJvbGVzIjpbIm1hbmFnZS1hY2NvdW50IiwibWFuYWdlLWFjY291bnQtbGlua3MiLCJ2aWV3LXByb2ZpbGUiXX19LCJzY29wZSI6InByb2ZpbGUgZW1haWwiLCJzaWQiOiI1MDc3MWVjYS04NmI2LTQ1NDAtYTM0YS03ZDIwYTNmMDk5N2QiLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwibmFtZSI6IlRlc3QgVXNlciIsInByZWZlcnJlZF91c2VybmFtZSI6InRlc3R1c2VyIiwiZ2l2ZW5fbmFtZSI6IlRlc3QiLCJmYW1pbHlfbmFtZSI6IlVzZXIiLCJlbWFpbCI6InRlc3R1c2VyQGRpZ2l0YWxtb25leS5jb20ifQ.k7Gijc7ULPK0riJqjO051sLjFdb9infaV15NAzAJiB2p0f68jvqpVdV4wJOl2h42jnhsh2s79kT9Rsg4IrC2aMeOHVSkHz1Kj0yPOBzIhF4HVCl2I1GK0pWA7m5PkxivH8lJ7FQBiohzpWgo1v7srASMoxVW0GMgw_oYCVu5Rh9eU5XWV0mc-oLcTRe77fHBHqjEDtOMe01gUl6_-YcBvATb_YlCfJvB5TIuoA8_6eqSmhqP9TGpx8uUpHtGtXpWLw32NCNFHrEYYAd4bw1qxbzNyDgyGUU6xhw_oUEW415v_dfDEzyxr7KeG1FtWSQhuPVPyHjrkOKLyxqsEB9M_A")
                .contentType(ContentType.JSON)
                .when().post("/logout");

        Assertions.assertEquals(200, response.getStatusCode());

    }
    @Test
    @Tag("Smoke")
    @DisplayName("Test invalid credentials user login")
    @Order(4)
    public void testInvalidCredentialsLoginUser() {

        Login user = Login.builder()
                .user("user test")
                .password("44444").build();

        response = given()
                .body(user)
                .contentType(ContentType.JSON)
                .when().post("/login");

        Assertions.assertEquals(401, response.getStatusCode());

    }

    @Test
    @Tag("Smoke")
    @DisplayName("Test update user")
    @Order(5)
    public void testUpdateUsuario() {
        UserUpdateDTO user = new UserUpdateDTO();
        user.setUsername("UserTestUpdate");
        user.setFirstName("nombreTestUpdate");
        user.setLastName("apellidoTestUpdate");
        user.setEmail("test4@digitalmoney.com");
        user.setPhone("+57-2234-34555");
        user.setDni(1234555);
        user.setPassword("prueba123*");

        response = given()
                .header("Authorization", "Bearer eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJzckdqX0ZXb2s0ellCN0lUZXlzeFNJNXFrclpqbmYzdmNFUGFJYTBNRkZ3In0.eyJleHAiOjE2NjkzMTY4MTgsImlhdCI6MTY2OTMxNTAxOCwianRpIjoiNDczZmI2ZmMtZGQzNS00ZjBjLThmNTUtNjgyZDlhMDQxYjkwIiwiaXNzIjoiaHR0cHM6Ly9hdXRoLmRpZ2l0YWxtb25leS5jbGljay9yZWFsbXMvdXNlcnMiLCJhdWQiOiJhY2NvdW50Iiwic3ViIjoiNjdmOTY0M2ItZGUyZC00NGIyLWI4NDAtZjg4OTkxNWM1ZWJmIiwidHlwIjoiQmVhcmVyIiwiYXpwIjoiYXBpLXVzZXJzIiwic2Vzc2lvbl9zdGF0ZSI6ImRiMTZlNGNiLWEzMjgtNDcyMy1hNTY0LWEyNmUwMThmODkzOCIsImFjciI6IjEiLCJyZWFsbV9hY2Nlc3MiOnsicm9sZXMiOlsib2ZmbGluZV9hY2Nlc3MiLCJ1bWFfYXV0aG9yaXphdGlvbiIsImRlZmF1bHQtcm9sZXMtdXNlcnMiXX0sInJlc291cmNlX2FjY2VzcyI6eyJhY2NvdW50Ijp7InJvbGVzIjpbIm1hbmFnZS1hY2NvdW50IiwibWFuYWdlLWFjY291bnQtbGlua3MiLCJ2aWV3LXByb2ZpbGUiXX19LCJzY29wZSI6InByb2ZpbGUgZW1haWwiLCJzaWQiOiJkYjE2ZTRjYi1hMzI4LTQ3MjMtYTU2NC1hMjZlMDE4Zjg5MzgiLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwibmFtZSI6Im5vbWJyZVRlc3RVcGRhdGUgYXBlbGxpZG9UZXN0VXBkYXRlIiwicHJlZmVycmVkX3VzZXJuYW1lIjoidXNlcnRlc3R1cGRhdGUiLCJnaXZlbl9uYW1lIjoibm9tYnJlVGVzdFVwZGF0ZSIsImZhbWlseV9uYW1lIjoiYXBlbGxpZG9UZXN0VXBkYXRlIiwiZW1haWwiOiJ0ZXN0NEBkaWdpdGFsbW9uZXkuY29tIn0.f_VZ9kIg9d_ayte37KFInPQYHXi3Z7-aQRpzV6NjYRD6WsA3wBlD-QU5u1oJ9AdlXtLFcIK1Jl4y_FHZ2MhhO8j9zQ0rFS9BFTr_SpGdz3-b_ENdCVLiuDlgj7zeKas7ZNbWO3kvpaSuGYbfXZD_Y_HBhxZQzbCsHDiycjdcGh9ixZTVKCCuWRbUKrAkxwNoyQoxDAL7Ehooj3Pwuo1n5hasVGcwmH_bap5S_HLjW_Rh8i1_3c2XUTDVYj5GqNE61KW137rRJfOThJStClefCya4fH9MjpDOd7gpPCdy9puBwM02UQb7PeB4ZYMpqTavbaiv_5OM8JQ2a3T3EVWz3A")
                .contentType("application/json")
                .body(user)
                .when().put("/update");

        Assertions.assertEquals(200, response.getStatusCode());
    }

}
