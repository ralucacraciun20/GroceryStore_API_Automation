package api.test;

import io.restassured.RestAssured;

import org.testng.annotations.Test;

public class AuthTest extends BaseTest {

    @Test
    public void apiAuthTest() {
        RestAssured
                .given()
                .header("Content-Type", "application/json")
                     .body("""
                        {
                            "clientName":"Raluca",
                            "clientEmail":"raluc12a@1254.com"
                        }""")
                .when().post("/api-clients")
                .then()
                    .log().body();
    }
}
