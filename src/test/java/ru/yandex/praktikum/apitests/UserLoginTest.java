package ru.yandex.praktikum.apitests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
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
    private User user;

    /**
     * Подготовка тестовых данных перед каждым тестом.
     * Создает и регистрирует пользователя для тестов.
     */
    @Before
    public void setUp() {
        user = TestData.generateUniqueUser();
        Response registerResponse = UserApi.registerUser(user);

        assertEquals("Регистрация должна быть успешной", SC_OK, registerResponse.statusCode());
        accessToken = registerResponse.path("accessToken");
        assertNotNull("AccessToken не должен быть null", accessToken);
    }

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
    @Description("Авторизация с правильным email и паролем: должен вернуться статус 200 и токены доступа")
    public void loginWithExistingUserShouldReturnSuccess() {
        LoginRequest loginRequest = new LoginRequest(user.getEmail(), user.getPassword());
        Response loginResponse = UserApi.loginUser(loginRequest);

        assertEquals("Статус код должен быть 200", SC_OK, loginResponse.statusCode());
        assertTrue("Поле success должно быть true", loginResponse.path("success"));
        assertEquals("Email должен совпадать", user.getEmail().toLowerCase(), loginResponse.path("user.email"));
        assertNotNull("AccessToken не должен быть null", loginResponse.path("accessToken"));
        assertNotNull("RefreshToken не должен быть null", loginResponse.path("refreshToken"));
    }

    /**
     * Тестирует попытку авторизации с неверным логином.
     * Проверяет возврат ошибки 401 с соответствующим сообщением.
     */
    @Test
    @DisplayName("Вход с неверным логином")
    @Description("Авторизация с неверным логином и правильным паролем: должна вернуться ошибка 401 о неверных данных")
    public void loginWithInvalidLoginShouldReturn401Unauthorized() {
        LoginRequest loginRequest = new LoginRequest("nonexistent@test.com", user.getPassword());
        Response loginResponse = UserApi.loginUser(loginRequest);

        assertEquals("Статус код должен быть 401", SC_UNAUTHORIZED, loginResponse.statusCode());
        assertFalse("Поле success должно быть false", loginResponse.path("success"));
        assertEquals("Сообщение об ошибке должно совпадать", "email or password are incorrect", loginResponse.path("message"));
    }

    /**
     * Тестирует попытку авторизации с неверным паролем.
     * Проверяет возврат ошибки 401 с соответствующим сообщением.
     */
    @Test
    @DisplayName("Вход с неверным паролем")
    @Description("Авторизация с правильным email и неверным паролем: должна вернуться ошибка 401 о неверных данных")
    public void loginWithInvalidPasswordShouldReturn401Unauthorized() {
        LoginRequest loginRequest = new LoginRequest(user.getEmail(), "wrongpassword");
        Response loginResponse = UserApi.loginUser(loginRequest);

        assertEquals("Статус код должен быть 401", SC_UNAUTHORIZED, loginResponse.statusCode());
        assertFalse("Поле success должно быть false", loginResponse.path("success"));
        assertEquals("Сообщение об ошибке должно совпадать", "email or password are incorrect", loginResponse.path("message"));
    }
}