package ru.yandex.praktikum.apitests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.yandex.praktikum.api.UserApi;
import ru.yandex.praktikum.models.User;
import ru.yandex.praktikum.utils.TestData;

import java.util.Arrays;
import java.util.Collection;

import static org.apache.http.HttpStatus.SC_FORBIDDEN;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

/**
 * Параметризованный тестовый класс для проверки создания пользователя с отсутствующими полями.
 * Тестирует различные сценарии регистрации пользователя без обязательных полей.
 */
@DisplayName("Тесты создания пользователя с отсутствующими полями")
@RunWith(Parameterized.class)
public class UserCreationMissingFieldsTest {

    private final User user;
    private final String testName;

    /**
     * Конструктор для параметризованного теста.
     *
     * @param testName название тестового сценария
     * @param user     объект пользователя с отсутствующим полем
     */
    public UserCreationMissingFieldsTest(String testName, User user) {
        this.testName = testName;
        this.user = user;
    }

    /**
     * Набор данных для параметризованного тестирования.
     * Содержит три сценария с отсутствующими полями: email, password и name.
     *
     * @return коллекция параметров для тестирования
     */
    @Parameterized.Parameters(name = "Отсутствующее поле: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"email", new User(null, TestData.getValidPassword(), TestData.getUserName())},
                {"password", new User(TestData.generateUniqueEmail(), null, TestData.getUserName())},
                {"name", new User(TestData.generateUniqueEmail(), TestData.getValidPassword(), null)}
        });
    }

    /**
     * Тестирует создание пользователя с отсутствующим обязательным полем.
     * Проверяет возврат ошибки 403 с соответствующим сообщением.
     */
    @Test
    @Description("Регистрация пользователя без обязательных полей: должна вернуться ошибка 403 о необходимости всех полей")
    public void createUserWithMissingFieldShouldReturn403Forbidden() {
        Response response = UserApi.registerUser(user);

        assertEquals("Статус код должен быть 403", SC_FORBIDDEN, response.statusCode());
        assertFalse("Поле success должно быть false", response.path("success"));
        assertEquals("Сообщение об ошибке должно совпадать", "Email, password and name are required fields", response.path("message"));
    }
}