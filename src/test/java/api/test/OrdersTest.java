package api.test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import data.Endpoint;
import data.Headers;
import data.PathParam;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class OrdersTest extends BaseTest{

    @Test
    public void createOrderTest() {
        File bodyJson = new File("src/main/java/data/json/ProductId.json");
        RestAssured
                .given()
                    .headers(Headers.contentAndAuthHeaders)
                .body(bodyJson)
                .when().post(Endpoint.ORDERS)
                .then()
                    .log().body();
    }

    @Test
    public void getSingleOrderTest() throws IOException {
        Response response = RestAssured
                .given()
                    .headers(Headers.contentAndAuthHeaders)
                    .pathParams(PathParam.orderIdParams)
                .when().get(Endpoint.ORDER_ID);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.getBody().asInputStream());
        String customerName = json.findValue("customerName").asText();
        System.out.println("customerName is " + customerName);
    }
}
