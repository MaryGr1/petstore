import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.apache.commons.lang3.RandomStringUtils;
import org.example.User;
import org.example.UserSteps;
import org.junit.Before;
import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;


public class UserTest extends BaseTest{

    private User user;
    UserSteps userSteps;
    Random random = new Random();


    @Before

    public void setUp() {

        super.setUp();
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
        user = new User();
        userSteps = new UserSteps(reqSpec);
        Faker faker = new Faker();
        user.setId(random.nextInt(1000000000));
        user.setUserName(RandomStringUtils.randomAlphabetic(8));
        user.setPassword(RandomStringUtils.randomAlphabetic(8));
        user.setFirstName("FirstName");
        user.setLastName("LastName");
        user.setEmail(faker.internet().emailAddress());
        user.setPhone("123-456-7890");
        user.setUserStatus(0);
    }

    @Test

    public void creatingUserTest(){
        String actualMessage = userSteps
                .createUser(user)
                .statusCode(200)
                .extract()
                .path("message");
        String expectedMessage = String.valueOf(user.getId());
        assertEquals(expectedMessage, actualMessage);
    }

    @Test

    public void userCorrectTest(){
        userSteps.createUser(user);
        String actualMessage = userSteps
                .userCorrect(user)
                .statusCode(200)
                .extract()
                .path("message");
        String expectedMessage = String.valueOf(user.getId());
        assertEquals(expectedMessage, actualMessage);
    }



}
