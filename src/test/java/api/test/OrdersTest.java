package api.test;

import data.Constants;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class OrdersTest extends BaseTest{

    @Test
    public void createOrderTest() {
        RestAssured
                .given()
                    .header("Content-Type","application/json")
                    .header("Authorization", "Bearer ac12da710570c24669fdeb981f3ca6a296a8c3ec242d453f858caa1cdc54eec2")
                .body("""
                        {
                            "cartId":"tgc4jVGZHlEA6yhccXrgV",
                            "customerName": "Anaa"
                        }""")
                .when().post("/orders")
                .then()
                    .log().body();
    }

    @Test
    public void getSingleOrderTest() {
        RestAssured
                .given()
                    .header("Content-Type","application/json")
                     .header("Authorization", "Bearer ac12da710570c24669fdeb981f3ca6a296a8c3ec242d453f858caa1cdc54eec2")
                     .pathParam("orderId", Constants.ORDER_ID)
                .when().get("/orders/{orderId}")
                .then()
                     .log().body();
    }
}
