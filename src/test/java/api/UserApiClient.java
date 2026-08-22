package api;

import io.qameta.allure.Step;
import model.ListUsersModel;
import model.ListUsersResponseModel;
import model.SuccessUserCreateModel;
import model.SuccessUserUpdate;
import model.UserModel;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_NO_CONTENT;
import static org.apache.http.HttpStatus.SC_OK;
import static specs.Specification.requestSpec;
import static specs.Specification.responseSpec;

public class UserApiClient {

    @Step("Отправить GET /users?page={page}")
    public ListUsersResponseModel getUsers(int page) {
        return given(requestSpec())
                .queryParam("page", page)
                .when()
                .get("/users")
                .then()
                .spec(responseSpec())
                .statusCode(SC_OK)
                .body(matchesJsonSchemaInClasspath("schemas/schema_list_users.json"))
                .extract().as(ListUsersResponseModel.class);
    }

    @Step("Отправить GET /users/{userId}")
    public ListUsersModel getUserById(int userId) {
        return given(requestSpec())
                .when()
                .get("/users/{userId}", userId)
                .then()
                .spec(responseSpec())
                .statusCode(SC_OK)
                .body(matchesJsonSchemaInClasspath("schemas/schema_single_users.json"))
                .extract().jsonPath().getObject("data", ListUsersModel.class);
    }

    @Step("Отправить POST /users")
    public SuccessUserCreateModel createUser(UserModel body) {
        return given(requestSpec())
                .body(body)
                .when()
                .post("/users")
                .then()
                .spec(responseSpec())
                .statusCode(SC_CREATED)
                .body(matchesJsonSchemaInClasspath("schemas/schema_create_user.json"))
                .extract().as(SuccessUserCreateModel.class);
    }

    @Step("Отправить PATCH /users/{userId}")
    public SuccessUserUpdate updateUser(int userId, UserModel body) {
        return given(requestSpec())
                .body(body)
                .when()
                .patch("/users/{userId}", userId)
                .then()
                .spec(responseSpec())
                .statusCode(SC_OK)
                .body(matchesJsonSchemaInClasspath("schemas/schema_update_user.json"))
                .extract().as(SuccessUserUpdate.class);
    }

    @Step("Отправить DELETE /users/{userId}")
    public void deleteUser(int userId) {
        given(requestSpec())
                .when()
                .delete("/users/{userId}", userId)
                .then()
                .statusCode(SC_NO_CONTENT);
    }
}
