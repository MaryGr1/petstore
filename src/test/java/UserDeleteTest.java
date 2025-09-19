import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.ValidatableResponse;
import org.example.UserSteps;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class UserDeleteTest extends BaseTest{

    UserSteps userSteps;

    private String usernameToSearch;
    private int statusCode;
    private String expectedErrorMessage;


    public UserDeleteTest(String usernameToSearch, int statusCode, String expectedErrorMessage) {
        this.usernameToSearch = usernameToSearch;
        this.statusCode = statusCode;
        this.expectedErrorMessage = expectedErrorMessage;
    }

    @Parameterized.Parameters

    public static Object[][] deleteUser(){
        return new Object[][]{
                {"string", 200, "string"},
                {"ваплдж", 400, "Invalid username supplied"},
                {"testovichok", 404, "User not found"}
        };
    }

    @Before

    public void setUp(){

        super.setUp();
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
        userSteps = new UserSteps(reqSpec);

    }

    @Test

    public void UserDeleteParameterizedTest(){
        ValidatableResponse response = userSteps
                .deleteUser(usernameToSearch)
                .statusCode(statusCode);


            String actualMessage = response.extract().path("message");
            assertEquals(expectedErrorMessage, actualMessage);
    }
}
