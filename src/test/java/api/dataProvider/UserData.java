package api.dataProvider;

import com.google.gson.JsonObject;

import java.io.FileNotFoundException;

import static data.reader.ReadDataFromJson.dataModel;

public class UserData {

    String email;
    JsonObject registerObject = new JsonObject();
    JsonObject loginObject = new JsonObject();
    JsonObject updateProfileObject = new JsonObject();
    JsonObject forgotPasswordObject = new JsonObject();
    JsonObject changePasswordObject = new JsonObject();

    public JsonObject postRegisterData() throws FileNotFoundException {
        email = dataModel().Register.email;
        registerObject.addProperty("email", this.email);
        registerObject.addProperty("name", dataModel().Register.name);
        registerObject.addProperty("password", dataModel().Register.password);
        return registerObject;
    }

    public JsonObject postLoginData(boolean newPassword) throws FileNotFoundException {
        loginObject.addProperty("email", this.email);
        loginObject.addProperty("password", dataModel().Register.password);
        if (newPassword)
        {
            loginObject.addProperty("password", dataModel().UpdatedData.newPassword);
        }
        return loginObject;
    }
    public JsonObject patchProfileData() throws FileNotFoundException {
        updateProfileObject.addProperty("name",dataModel().UpdatedData.newName);
        return updateProfileObject;
    }
    public JsonObject postForgotPasswordData()
    {
        forgotPasswordObject.addProperty("email", this.email);
        return forgotPasswordObject;
    }
    public JsonObject postChangePasswordData() throws FileNotFoundException {
        changePasswordObject.addProperty("currentPassword",dataModel().Register.password);
        changePasswordObject.addProperty("newPassword",dataModel().UpdatedData.newPassword);
        return changePasswordObject;
    }
    public String getEmail()
    {
        return email;
    }

    public String getName() throws FileNotFoundException {
        return dataModel().Register.name;
    }
    public String getUpdateName() throws FileNotFoundException {
        return dataModel().UpdatedData.newName;
    }
}
