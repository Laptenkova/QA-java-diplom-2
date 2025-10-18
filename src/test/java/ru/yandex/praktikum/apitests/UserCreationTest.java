package ru.yandex.praktikum.apitests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import ru.yandex.praktikum.api.UserApi;
import ru.yandex.praktikum.models.User;

import static org.apache.http.HttpStatus.SC_FORBIDDEN;
import static org.junit.Assert.*;

/**
 * Тестовый класс для проверки функциональности создания пользователей.
 * Содержит тесты для успешного создания и обработки дубликатов пользователей.
 */
@DisplayName("Тесты создания пользователя")
public class UserCreationTest extends BaseTest {

    /**
     * Тестирует успешное создание уникального пользователя.
     * Проверяет статус код 200 и корректность данных в ответе.
     */
    @Test
    @DisplayName("Создание уникального пользователя")
    @Description("Регистрация нового пользователя с уникальным email: должен вернуться статус 200 и данные пользователя")
    public void createUniqueUserShouldReturnSuccess() {

        assertNotNull("Пользователь должен быть создан", user);
        assertNotNull("Email должен быть заполнен", user.getEmail());
        assertNotNull("Name должен быть заполнен", user.getName());
        assertNotNull("AccessToken не должен быть null", accessToken);
    }

    /**
     * Тестирует попытку создания пользователя с уже зарегистрированным email.
     * Проверяет возврат ошибки 403 с соответствующим сообщением.
     */
    @Test
    @DisplayName("Создание пользователя, который уже зарегистрирован")
    @Description("Регистрация пользователя с уже существующим email: должна вернуться ошибка 403 о существующем пользователе")
    public void createDuplicateUserShouldReturn403Forbidden() {
        Response firstResponse = UserApi.registerUser(user);

        User duplicateUser = new User(user.getEmail(), "anotherPassword", "AnotherName");
        Response secondResponse = UserApi.registerUser(duplicateUser);

        assertEquals("Статус код должен быть 403", SC_FORBIDDEN, secondResponse.statusCode());
        assertFalse("Поле success должно быть false", secondResponse.path("success"));
        assertEquals("Сообщение об ошибке должно совпадать", "User already exists", secondResponse.path("message"));
    }
}