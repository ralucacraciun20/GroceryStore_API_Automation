package api.test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import data.Endpoint;
import data.Headers;
import data.PathParam;
import data.Constants;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class CartTest extends BaseTest {

    @Test
    public void createCart() throws IOException {
        Response response = RestAssured
                .given()
                .when().post(Endpoint.CARTS);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.getBody().asInputStream());
        String cartId = json.findValue("cartId").asText();
        System.out.println("cartId is " + cartId);
    }

    @Test
    public void addItemToCart() throws IOException {
        File jsonBody = new File("src/main/java/data/json/ProductBody.json");
        Response response = RestAssured
                .given()
                .headers(Headers.contentHeader)
                .body(jsonBody)
                .pathParams(PathParam.cartIdParams)
                .when().post(Endpoint.CART_ITEMS);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.getBody().asInputStream());
        String itemId = json.findValue("itemId").asText();
        System.out.println("itemId is " + itemId);
    }

    @Test
    public void getCartTest() throws IOException {
        Response response = RestAssured
                .given()
                .pathParams(PathParam.cartIdParams)
                .when().get(Endpoint.CART_ID);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.getBody().asInputStream());
        String productId = json.findValue("productId").asText();
        System.out.println("productId is " + productId);
    }

    @Test
    public void modifyItemTest() {
        File bodyJson = new File("src/main/java/data/json/Quantity.json");
        RestAssured
                .given()
                .headers(Headers.contentHeader)
                .body(bodyJson)
                .pathParams(PathParam.cartIdParams)
                .pathParam(PathParam.ITEM_ID, Constants.ITEM_ID)
                .when().patch(Endpoint.ITEM_ID)
                .then().statusCode(204)
                .log().body();
    }

    @Test
    public void replaceItemTest() {
        File jsonBody = new File("src/main/java/data/json/ProductId.json");
        RestAssured
                .given()
                .headers(Headers.contentHeader)
                .body(jsonBody)
                .pathParams(PathParam.cartIdParams)
                .pathParam(PathParam.ITEM_ID, Constants.ITEM_ID)
                .when().put(Endpoint.ITEM_ID)
                .then().statusCode(204)
                .log().body();
    }
}
