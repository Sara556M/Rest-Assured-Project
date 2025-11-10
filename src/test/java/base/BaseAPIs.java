package base;

import api.dataProvider.UserData;
import api.service.UserEndPoints;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;

public class BaseAPIs {

    protected UserEndPoints userEndPoints;
    protected UserData userData;
    protected String Token=null;
    @BeforeSuite
    public void setUp()
    {
        RestAssured.baseURI = "https://practice.expandtesting.com/notes/api";
        userEndPoints = new UserEndPoints();
        userData = new UserData();
    }
}
