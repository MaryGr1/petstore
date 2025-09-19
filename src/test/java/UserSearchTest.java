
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

public class UserSearchTest extends BaseTest{

    UserSteps userSteps;

    private String usernameToSearch;
    private int statusCode;
    private String expectedErrorMessage;


    public UserSearchTest(String usernameToSearch, int statusCode, String expectedErrorMessage) {
        this.usernameToSearch = usernameToSearch;
        this.statusCode = statusCode;
        this.expectedErrorMessage = expectedErrorMessage;
    }

    @Parameterized.Parameters

    public static Object[][] searchUser(){
        return new Object[][]{
                {"string", 200, null},
                {"ваплдж", 400, "Invalid username supplied"},
                {"testovichok", 404, "User not found"}
        };
    }

    @Before

    public void setUp(){

        super.setUp();
        userSteps = new UserSteps(reqSpec);
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());


    }

    @Test

    public void UserSearchParameterizedTest(){
        ValidatableResponse response = userSteps
                .findUserByLogin(usernameToSearch)
                .statusCode(statusCode);

        if (expectedErrorMessage != null) {

            String actualMessage = response.extract().path("message");
            assertEquals(expectedErrorMessage, actualMessage);
        }
    }




}
