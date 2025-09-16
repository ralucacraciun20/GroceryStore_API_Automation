package api.test;

import data.Constants;

import io.restassured.RestAssured;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BaseTest {

    @BeforeTest
    public void setUp() {
        RestAssured.baseURI = "https://simple-grocery-store-api.click";
    }

}
