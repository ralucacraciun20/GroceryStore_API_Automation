package api.test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import data.Endpoint;
import data.PathParam;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class ProductsTest extends BaseTest {

    @Test
    public void getStatusTest() throws IOException {
       Response response = RestAssured
                .given()
                .when().get(Endpoint.CLIENTS);
        Assert.assertTrue(response.asString().contains("UP") && response.asString().contains("status"));
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.getBody().asInputStream());
        String statusValue = json.findValue(Endpoint.STATUS).asText();
        System.out.println("Status is " +  statusValue);
    }

    @Test
    public void getProductsTest() throws IOException {
       Response response =  RestAssured
                .given()
                .when().get(Endpoint.PRODUCTS);
       Assert.assertTrue(response.asString().contains("id"));
       Assert.assertTrue(response.asString().contains("category"));
       Assert.assertTrue(response.asString().contains("name"));
       Assert.assertTrue(response.asString().contains("inStock"));

       ObjectMapper mapper = new ObjectMapper();
       JsonNode json = mapper.readTree(response.getBody().asInputStream());
       String category = json.findValue("category").asText();
       System.out.println("Category is " + category);
    }

    @Test
    public void getProductTest() throws IOException {
        Response response = RestAssured
                .given()
                    .pathParam(PathParam.PRODUCT_ID, 3486)
                .when().get(Endpoint.PRODUCT_ID);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.getBody().asInputStream());
        String id = json.findValue("id").asText();
        System.out.println("Id is " + id);
    }

    @Test
    public void getProductTest2() throws IOException {
        Response response =  RestAssured
                .given()
                .when().get("/products/3486");
        response.then().statusCode(200).log().body();
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.getBody().asInputStream());
        String productName = json.findValue("productName").asText();
        System.out.println("productName is " + productName);
    }
}
