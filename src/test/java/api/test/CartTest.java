package api.test;

import data.Constants;
import io.restassured.RestAssured;

import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void createCart() {
        RestAssured
                .given()
                .when().post("/carts")
                .then().statusCode(201)
                .log().body();
    }

    @Test
    public void addItemToCart() {
        RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body("""
                        {
                            "productId":"3486",
                            "quantity":"2"
                        }
                        """)
                .pathParam("cartId", Constants.CART_ID)
                .when().post("/carts/{cartId}/items")
                .then().statusCode(201)
                .log().body();
    }

    @Test
    public void getCartTest() {
        RestAssured
                .given()

                .pathParam("cartId", Constants.CART_ID)
                .when().get("/carts/{cartId}")
                .then().statusCode(200)
                .log().body();
    }

    @Test
    public void modifyItemTest() {
        RestAssured
                .given()
                .header("Content-Type","application/json")
                .body("""
                        {
                            "quantity": "1"
                        }""")
                .pathParam("cartId", Constants.CART_ID)
                .pathParam("itemId", Constants.ITEM_ID)
                .when().patch("/carts/{cartId}/items/{itemId}")
                .then().statusCode(204)
                .log().body();
    }

    @Test
    public void replaceItemTest() {
      RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body("""
                        {
                            "productId":"3486"
                        }""")
                .pathParam("cartId", Constants.CART_ID)
                .pathParam("itemId", Constants.ITEM_ID)
                .when().put("/carts/{cartId}/items/{itemId}")
                .then().statusCode(204)
                .log().body();
    }

}
