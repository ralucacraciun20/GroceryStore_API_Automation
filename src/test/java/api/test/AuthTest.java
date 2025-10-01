package api.test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import data.Constants;
import data.Endpoint;
import data.Headers;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class AuthTest extends BaseTest {

    @Test
    public void apiAuthTest() throws IOException {
       File jsonBody = new File("src/main/java/data/UserAuthBody.json");
       Response response =  RestAssured
                .given()
                .headers(Headers.contentHeader)
                     .body(jsonBody)
                .when().post(Endpoint.CLIENTS);

                response.then().statusCode(201)
                    .log().body();

        Assert.assertTrue(response.asString().contains(Constants.ACCESS_TOKEN));

        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.getBody().asInputStream());
        String tokenValue = json.findValue(Constants.ACCESS_TOKEN).asText();
        System.out.println("Token is " + tokenValue);
    }
}
