package api.tests;

import api.service.UserEndPoints;
import base.BaseAPIs;
import com.google.gson.JsonObject;
import data.DataModelClasses.DataModel;
import data.DataModelClasses.Register;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static data.reader.ReadDataFromJson.dataModel;

public class UserTests extends BaseAPIs {

    @BeforeMethod
    public void goHome() {
        RestAssured.basePath = "/users";
    }


    /** ------------------------ Test Cases ------------------------ **/

    @Test
    public void testPostRegister() throws FileNotFoundException {

                userEndPoints.postRegister(userData.postRegisterData())
                        .then()
                .statusCode(201)
                .body("success", is(true))
                .body("message", is("User account created successfully"))
                .body("data.name", is(userData.getName()))
                .body("data.email", is(userData.getEmail()))
                .body("data.id", is(notNullValue()));
    }

    @Test(dependsOnMethods = "testPostRegister")
    public void testLoginInitial() throws FileNotFoundException {
        Response response = userEndPoints.postLogin(userData.postLoginData(false));
                response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("data.email", is(userData.getEmail()))
                .body("data.id", is(notNullValue()))
                .body("message", is("Login successful"));
        Token = response.jsonPath().getString("data.token");
    }

    @Test(dependsOnMethods = "testLoginInitial")
    public void testGetProfile() throws FileNotFoundException {
        userEndPoints.getProfile(Token)
                        .then()
                .body("success", is(true))
                .body("message", equalTo("Profile successful"))
                .body("data.id", is(notNullValue()))
                .body("data.name", equalTo(userData.getName()))
                .body("data.email", equalTo(userData.getEmail()));

    }

    @Test(dependsOnMethods = "testGetProfile")
    public void testPatchProfile() throws FileNotFoundException {
        userEndPoints.updateProfile(Token,userData.patchProfileData())
                .then()
                .body("success", is(true))
                .body("message", equalTo("Profile updated successful"))
                .body("data.name", equalTo(userData.getUpdateName()))
                .body("data.email", equalTo(userData.getEmail()));
    }

    @Test(dependsOnMethods = "testPatchProfile")
    public void testForgotPassword() {
        userEndPoints.forgotPassword(userData.postForgotPasswordData())
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("message", equalTo("Password reset link successfully sent to " + userData.getEmail() + ". Please verify by clicking on the given link"));
    }

    @Test(dependsOnMethods = "testForgotPassword")
    public void testChangePassword() throws FileNotFoundException {
        userEndPoints.changePassword(Token,userData.postChangePasswordData())
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("message", equalTo("The password was successfully updated"));
    }

    @Test(dependsOnMethods = "testChangePassword")
    public void testLoginAfterPasswordChange() throws FileNotFoundException {
        Response response=userEndPoints.postLogin(userData.postLoginData(true));
        Token = response.jsonPath().getString("data.token");
    }

    @Test(dependsOnMethods = "testLoginAfterPasswordChange")
    public void testLogout() {
        userEndPoints.logout(Token)
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("message", equalTo("User has been successfully logged out"));
    }
    @Test(dependsOnMethods = "testLogout")
    public void testLoginToGetTokenAfterDelete() throws FileNotFoundException {
        Response response=userEndPoints.postLogin(userData.postLoginData(true));
        Token = response.jsonPath().getString("data.token");
    }

    @Test(dependsOnMethods = "testLoginToGetTokenAfterDelete")
    public void testDeleteAccount() {
       userEndPoints.deleteAccount(Token)
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("message", equalTo("Account successfully deleted"));
    }

    @Test(dependsOnMethods = "testDeleteAccount")
    public void testLoginAfterDelete() throws FileNotFoundException {
        userEndPoints.postLogin(userData.postLoginData(true))
                .then()
                .statusCode(401)
                .assertThat().body("success", is(false))
                .body("message", equalTo("Incorrect email address or password"));

    }
}
