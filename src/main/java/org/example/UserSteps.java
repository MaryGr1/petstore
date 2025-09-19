package org.example;

import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class UserSteps {
    String userName;
    public String endpoint = "/user/" + userName;

    private final RequestSpecification reqSpec;

    public UserSteps(RequestSpecification reqSpec) {
        this.reqSpec = reqSpec;
    }


    public ValidatableResponse createUser(User user){
        return given()
                .spec(reqSpec)
                .header("Content-type", "application/json")
                .and()
                .body(user)
                .when()
                .post("/user")
                .then();
    }


    public ValidatableResponse findUserByLogin(String userName) {
        String endpoint = "/user/" + userName;

        return given()
                .spec(reqSpec)
                .header("Content-type", "application/json")
                .when()
                .get(endpoint)
                .then();
    }

    public ValidatableResponse userCorrect(User user) {

        return given()
                .spec(reqSpec)
                .header("Content-type", "application/json")
                .and()
                .body(user)
                .when()
                .put(endpoint)
                .then();
    }

    public ValidatableResponse deleteUser(String userName) {
        String endpoint = "/user/" + userName;

        return given()
                .spec(reqSpec)
                .header("Content-type", "application/json")
                .when()
                .delete(endpoint)
                .then();
    }

}
