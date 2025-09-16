package api.test;

import io.restassured.RestAssured;

import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {

    @Test
    public void getStatusTest() {
        RestAssured
                .given()
                .when().get("/status")
                .then().statusCode(200)
                    .log().status()
                    .log().body();
    }

    @Test
    public void getProductsTest() {
        RestAssured
                .given()
                    .queryParam("category", "bread-bakery")
                    .queryParam("results", 3)
                .when().get("/products")
                .then().statusCode(200)
                    .log().body();
    }

    @Test
    public void getProductTest() {
        RestAssured
                .given()
                    .pathParam("productId", 3486)
                .when().get("/products/{productId}")
                .then().statusCode(200)
                    .log().body();
    }

    @Test
    public void getProductTest2() {
        RestAssured
                .given()
                .when().get("/products/3486")
                .then().statusCode(200)
                .log().body();

    }
}
