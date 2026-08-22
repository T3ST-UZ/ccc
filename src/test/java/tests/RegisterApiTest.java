package tests;

import api.RegisterApiClient;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import model.RegisterModel;
import model.SuccessRegisterModel;
import model.UnsuccessfulRegisterModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;

@Owner("Diplom")
@Epic("ReqRes API")
@Feature("Регистрация")
@Story("Успешная и неуспешная регистрация пользователя")
public class RegisterApiTest extends TestBase {

    private final RegisterApiClient registerApi = new RegisterApiClient();

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Успешная регистрация пользователя ")
    void successfulRegisterUserTest() {
        RegisterModel registerBody = new RegisterModel(config.password(), config.email());

        SuccessRegisterModel response = registerApi.register(registerBody);

        step("Проверить id и token", () -> {
            assertThat(response.getId()).isNotNull();
            assertThat(response.getToken()).isNotNull();
        });
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Регистрация с незаполненными email/password")
    void unsuccessfulRegisterUserTest() {
        UnsuccessfulRegisterModel response = registerApi.registerWithoutData();

        step("Проверить текст ошибки", () ->
                assertThat(response.getError()).isEqualTo(testData.errorRegister));
    }
}
