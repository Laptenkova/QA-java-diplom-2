package ru.yandex.praktikum.apitests;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import ru.yandex.praktikum.api.UserApi;
import ru.yandex.praktikum.models.User;
import ru.yandex.praktikum.utils.TestData;

import static org.apache.http.HttpStatus.SC_FORBIDDEN;
import static org.apache.http.HttpStatus.SC_OK;
import static org.junit.Assert.*;

/**
 * Тестовый класс для проверки функциональности создания пользователей.
 * Содержит тесты для успешного создания и обработки дубликатов пользователей.
 */
@DisplayName("Тесты создания пользователя")
public class UserCreationTest {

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
     * Тестирует успешное создание уникального пользователя.
     * Проверяет статус код 200 и корректность данных в ответе.
     */
    @Test
    @DisplayName("Создание уникального пользователя")
    public void createUniqueUser_ShouldReturnSuccess() {
        User user = TestData.generateUniqueUser();

        Response response = UserApi.registerUser(user);

        assertEquals("Статус код должен быть 200", SC_OK, response.statusCode());
        assertTrue("Поле success должно быть true", response.path("success"));
        assertEquals("Email должен совпадать", user.getEmail().toLowerCase(), response.path("user.email"));
        assertEquals("Name должен совпадать", user.getName(), response.path("user.name"));
        assertNotNull("AccessToken не должен быть null", response.path("accessToken"));

        accessToken = response.path("accessToken");
    }

    /**
     * Тестирует попытку создания пользователя с уже зарегистрированным email.
     * Проверяет возврат ошибки 403 с соответствующим сообщением.
     */
    @Test
    @DisplayName("Создание пользователя, который уже зарегистрирован")
    public void createDuplicateUser_ShouldReturn403Forbidden() {
        User user = TestData.generateUniqueUser();

        Response firstResponse = UserApi.registerUser(user);
        accessToken = firstResponse.path("accessToken");

        User duplicateUser = new User(user.getEmail(), "anotherPassword", "AnotherName");
        Response secondResponse = UserApi.registerUser(duplicateUser);

        assertEquals("Статус код должен быть 403", SC_FORBIDDEN, secondResponse.statusCode());
        assertFalse("Поле success должно быть false", secondResponse.path("success"));
        assertEquals("Сообщение об ошибке должно совпадать", "User already exists", secondResponse.path("message"));
    }
}