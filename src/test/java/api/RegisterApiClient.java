package api;

import io.qameta.allure.Step;
import model.RegisterModel;
import model.SuccessRegisterModel;
import model.UnsuccessfulRegisterModel;

import static io.restassured.RestAssured.given;
import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.apache.http.HttpStatus.SC_OK;
import static specs.Specification.requestSpec;
import static specs.Specification.responseSpec;

public class RegisterApiClient {

    @Step("Отправить POST /register")
    public SuccessRegisterModel register(RegisterModel body) {
        return given(requestSpec())
                .body(body)
                .when()
                .post("/register")
                .then()
                .spec(responseSpec())
                .statusCode(SC_OK)
                .extract().as(SuccessRegisterModel.class);
    }

    @Step("Отправить POST /register без данных")
    public UnsuccessfulRegisterModel registerWithoutData() {
        return given(requestSpec())
                .body("{}")
                .when()
                .post("/register")
                .then()
                .spec(responseSpec())
                .statusCode(SC_BAD_REQUEST)
                .extract().as(UnsuccessfulRegisterModel.class);
    }
}
