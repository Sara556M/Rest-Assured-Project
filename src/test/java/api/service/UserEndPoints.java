package api.service;

import com.google.gson.JsonObject;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserEndPoints {

    public Response postRegister(JsonObject registerDataObject )
    {
        return given()
                .contentType(ContentType.JSON)
                .body(registerDataObject.toString())
                .when()
                .post("/register");
    }
    public Response postLogin(JsonObject loginDataObject)
    {
        return given()
                .contentType(ContentType.JSON)
                .body(loginDataObject.toString())
                .when()
                .post("/login");
    }

    public Response getProfile(String Token)
    {
        return given()
                    .header("x-auth-token", Token)
                    .when()
                    .get("/profile");
    }

    public Response updateProfile(String Token ,JsonObject updateProfileDataObject)
    {
        return given()
                    .contentType(ContentType.JSON)
                    .header("x-auth-token", Token)
                    .body(updateProfileDataObject.toString())
                    .when()
                    .patch("/profile");
    }
    public Response forgotPassword(JsonObject forgotPasswordDataObject)
    {
        return given()
                .contentType(ContentType.JSON)
                .body(forgotPasswordDataObject.toString())
                .when()
                .post("/forgot-password");
    }
    public Response changePassword(String Token , JsonObject changePasswordDataObject)
    {
        return given()
                .contentType(ContentType.JSON)
                .header("x-auth-token", Token)
                .body(changePasswordDataObject.toString())
                .when()
                .post("/change-password");
    }
    public Response logout(String Token)
    {
        return given()
                .header("x-auth-token", Token)
                .when()
                .delete("/logout");
    }
    public Response deleteAccount(String Token)
    {
        return  given()
                .header("x-auth-token", Token)
                .when()
                .delete("/delete-account");
    }

}
