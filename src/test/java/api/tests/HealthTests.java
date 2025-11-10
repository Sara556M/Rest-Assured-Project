package api.tests;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class HealthTests {

    @BeforeClass
    public void setUp()
    {
        RestAssured.baseURI = "https://practice.expandtesting.com/notes/api";
        RestAssured.basePath = "health-check";
    }
    @Test
    public void testGetHealthCheck() {

        given()
                .when().get()
                .then().assertThat().statusCode(200)
                .body("success",is(true))
                .body("message",equalTo("Notes API is Running"));
    }
}
