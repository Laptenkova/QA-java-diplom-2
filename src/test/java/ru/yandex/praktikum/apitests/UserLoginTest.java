package ru.yandex.praktikum.apitests;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import ru.yandex.praktikum.api.UserApi;
import ru.yandex.praktikum.models.LoginRequest;
import ru.yandex.praktikum.models.User;
import ru.yandex.praktikum.utils.TestData;

import static org.apache.http.HttpStatus.SC_OK;
import static org.apache.http.HttpStatus.SC_UNAUTHORIZED;
import static org.junit.Assert.*;

/**
 * Тестовый класс для проверки функциональности авторизации пользователей.
 * Содержит тесты для успешного входа и обработки неверных учетных данных.
 */
@DisplayName("Тесты логина пользователя")
public class UserLoginTest {

    private String accessToken;

    /**
     * Очистка тестовых данных после каждого теста.
     * Удаляет созданного пользователя, если он был зарегистрирован в тесте.
     */
    @After
    public void tearDown() {
        if (accessToken != null) {
            UserApi.deleteUser(accessToken);
        }
    }

    /**
     * Тестирует успешную авторизацию существующего пользователя.
     * Проверяет статус код 200, корректность данных пользователя и наличие токенов.
     */
    @Test
    @DisplayName("Вход под существующим пользователем")
    public void loginWithExistingUser_ShouldReturnSuccess() {
        User user = TestData.generateUniqueUser();
        Response registerResponse = UserApi.registerUser(user);
        accessToken = registerResponse.path("accessToken");

        LoginRequest loginRequest = new LoginRequest(user.getEmail(), user.getPassword());
        Response loginResponse = UserApi.loginUser(loginRequest);

        assertEquals("Статус код должен быть 200", SC_OK, loginResponse.statusCode());
        assertTrue("Поле success должно быть true", loginResponse.path("success"));
        assertEquals("Email должен совпадать", user.getEmail().toLowerCase(), loginResponse.path("user.email"));
        assertNotNull("AccessToken не должен быть null", loginResponse.path("accessToken"));
        assertNotNull("RefreshToken не должен быть null", loginResponse.path("refreshToken"));
    }

    /**
     * Тестирует попытку авторизации с неверными учетными данными.
     * Проверяет возврат ошибки 401 с соответствующим сообщением.
     */
    @Test
    @DisplayName("Вход с неверным логином и паролем")
    public void loginWithInvalidCredentials_ShouldReturn401Unauthorized() {
        LoginRequest loginRequest = new LoginRequest("nonexistent@test.com", "wrongpassword");
        Response loginResponse = UserApi.loginUser(loginRequest);

        assertEquals("Статус код должен быть 401", SC_UNAUTHORIZED, loginResponse.statusCode());
        assertFalse("Поле success должно быть false", loginResponse.path("success"));
        assertEquals("Сообщение об ошибке должно совпадать", "email or password are incorrect", loginResponse.path("message"));
    }
}