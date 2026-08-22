package tests;

import api.UserApiClient;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import model.ListUsersModel;
import model.ListUsersResponseModel;
import model.SuccessUserCreateModel;
import model.SuccessUserUpdate;
import model.UserModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;

@Owner("Diplom")
@Epic("ReqRes API")
@Feature("Пользователи")
@Story("CRUD операции с пользователями")
public class UserApiTest extends TestBase {

    private final UserApiClient userApi = new UserApiClient();

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Получение списка пользователей с параметром page=2")
    void getListUsersTest() {
        ListUsersResponseModel response = userApi.getUsers(testData.page);

        step("Проверить номер страницы", () ->
                assertThat(response.getPage()).isEqualTo(testData.page));
    }

    @ParameterizedTest(name = "Получение пользователя по id={0}")
    @Severity(SeverityLevel.CRITICAL)
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("Получение пользователя по id")
    void getSingleUserByIdTest(int userId) {
        ListUsersModel response = userApi.getUserById(userId);

        step("Проверить модель пользователя", () -> {
            assertThat(response.getId()).isEqualTo(userId);
            assertThat(response.getEmail()).isNotBlank();
            assertThat(response.getFirstName()).isNotBlank();
            assertThat(response.getLastName()).isNotBlank();
            assertThat(response.getAvatar()).isNotBlank();
        });
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Создание нового пользователя")
    void createNewUserTest() {
        UserModel userCreateBody = new UserModel(testData.name, testData.job);

        SuccessUserCreateModel response = userApi.createUser(userCreateBody);

        step("Проверить id, name, job и createdAt", () -> {
            assertThat(response.getId()).isNotNull();
            assertThat(response.getName()).isEqualTo(testData.name);
            assertThat(response.getJob()).isEqualTo(testData.job);
            assertThat(response.getCreatedAt()).startsWith(testData.getDate());
        });
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Обновление данных пользователя (PATCH)")
    void updateUserTest() {
        UserModel userUpdateBody = new UserModel(testData.updatedName, testData.updatedJob);

        SuccessUserUpdate response = userApi.updateUser(testData.id, userUpdateBody);

        step("Проверить name, job и updatedAt", () -> {
            assertThat(response.getName()).isEqualTo(testData.updatedName);
            assertThat(response.getJob()).isEqualTo(testData.updatedJob);
            assertThat(response.getUpdatedAt()).startsWith(testData.getDate());
        });
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Удаление пользователя")
    void deleteUserTest() {
        userApi.deleteUser(testData.id);
    }
}
