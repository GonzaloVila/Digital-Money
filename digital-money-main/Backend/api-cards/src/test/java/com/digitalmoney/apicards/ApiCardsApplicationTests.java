package com.digitalmoney.apicards;

import com.digitalmoney.apicards.internal.domains.entity.Card;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static io.restassured.RestAssured.given;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@TestPropertySource(properties = "server.port=9093")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ApiCardsApplicationTests {

	private static final String BASE_URI =  "http://localhost:9093/";
	private static Response response;
	@BeforeEach
	public void configuration() {
		RestAssured.baseURI = BASE_URI;
		RestAssured.basePath = "cards";
	}

	@Test
	@Tag("Smoke")
	@DisplayName("Test de registro de tarjeta")
	@Order(1)
	public void testCreateCard() {
		Card card = Card.builder()
				.accountId(1L)
				.company("Visa")
				.number("123456789123456")
				.date_expired("20/2026")
				.cvv("234-2")
				.dni(1234555)
				.type("Débito").build();

		response = given()
				.contentType("application/json")
				.header("Authorization", "Bearer eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJzckdqX0ZXb2s0ellCN0lUZXlzeFNJNXFrclpqbmYzdmNFUGFJYTBNRkZ3In0.eyJleHAiOjE2NjkzMTc3OTgsImlhdCI6MTY2OTMxNTk5OCwianRpIjoiMzY2MWQ5MTEtNGJiZS00YWYxLTgzZTEtMTVmYTllMDYxYjE1IiwiaXNzIjoiaHR0cHM6Ly9hdXRoLmRpZ2l0YWxtb25leS5jbGljay9yZWFsbXMvdXNlcnMiLCJhdWQiOiJhY2NvdW50Iiwic3ViIjoiNjdmOTY0M2ItZGUyZC00NGIyLWI4NDAtZjg4OTkxNWM1ZWJmIiwidHlwIjoiQmVhcmVyIiwiYXpwIjoiYXBpLXVzZXJzIiwic2Vzc2lvbl9zdGF0ZSI6ImQ5MDQyM2MxLWU1NjktNDhlMS05NDYzLTRlMzZlMWUwMDk1YyIsImFjciI6IjEiLCJyZWFsbV9hY2Nlc3MiOnsicm9sZXMiOlsib2ZmbGluZV9hY2Nlc3MiLCJ1bWFfYXV0aG9yaXphdGlvbiIsImRlZmF1bHQtcm9sZXMtdXNlcnMiXX0sInJlc291cmNlX2FjY2VzcyI6eyJhY2NvdW50Ijp7InJvbGVzIjpbIm1hbmFnZS1hY2NvdW50IiwibWFuYWdlLWFjY291bnQtbGlua3MiLCJ2aWV3LXByb2ZpbGUiXX19LCJzY29wZSI6InByb2ZpbGUgZW1haWwiLCJzaWQiOiJkOTA0MjNjMS1lNTY5LTQ4ZTEtOTQ2My00ZTM2ZTFlMDA5NWMiLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwibmFtZSI6Im5vbWJyZVRlc3RVcGRhdGUgYXBlbGxpZG9UZXN0VXBkYXRlIiwicHJlZmVycmVkX3VzZXJuYW1lIjoidXNlcnRlc3R1cGRhdGUiLCJnaXZlbl9uYW1lIjoibm9tYnJlVGVzdFVwZGF0ZSIsImZhbWlseV9uYW1lIjoiYXBlbGxpZG9UZXN0VXBkYXRlIiwiZW1haWwiOiJ0ZXN0NEBkaWdpdGFsbW9uZXkuY29tIn0.rIWgWn4Jqwgso7Dc1mU4JPTE_9X95dE02Y8n3sO9fedaPVR6Fc7v9iSzAeBqQ_PtKs-JWm159TQrB6b6OrvqElDw8xrCVvT_mL5oa_uxh8MnWaBpVkilFLjyjTK47uwWI86RfifhNkwXmxypFLk_CRzvBf07aKppOohR_NDdIOVRvIngjP0GULbt-938oKZ2a1DoOg4Z3xLoncLzZc_fb4mog7rTd0xCiG1PCSxpy-Ju-WLSE-bt9fxbvkiX6vW3S1VT-xpQbuyMY0K5RKXjKx2XvaTwAyJiQpWTX0_HU2hunQtiNI8QmB9auLdmE43SLxvCP6_WZQ8eKKGe7SyC6Q" )
				.body(card)
				.when().post("/create");

		Assert.assertEquals(201, response.getStatusCode());
	}

	@Test
	@Tag("Smoke")
	@DisplayName("Test get cards")
	@Order(2)
	public void getCards(){
		response = given()
				.contentType("application/json")
				.when().get("/cards");

		Assert.assertEquals(200, response.getStatusCode());
	}

	@Test
	@Tag("Smoke")
	@DisplayName("Test get card by ID")
	@Order(3)
	public void getCardsById(){
		response = given()
				.contentType("application/json")
				.when().get("/cards/1");

		Assert.assertEquals(200, response.getStatusCode());
	}

	@Test
	@Tag("Smoke")
	@DisplayName("Test delete card by ID")
	@Order(4)
	public void deleteCard(){
		Card card = Card.builder()
				.accountId(2L)
				.number("1234545")
				.date_expired("20/23")
				.cvv("123")
				.dni(123456).build();

		Response response = given()
				.contentType("application/json")
				.body(card)
				.when().post("/cards");

		given()
				.contentType("application/json")
				.when().delete("/cards/delete" + card.getAccountId());

		Assert.assertEquals(200, response.getStatusCode());
	}

}
