package ru.yandex.praktikum.apitests;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import ru.yandex.praktikum.api.UserApi;
import ru.yandex.praktikum.models.User;
import ru.yandex.praktikum.utils.TestData;

import static org.apache.http.HttpStatus.SC_OK;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

/**
 * Абстрактный базовый класс для тестов API.
 * Содержит общую логику подготовки и очистки тестовых данных.
 * Наследуется тестовыми классами, требующими регистрации пользователя.
 */
public abstract class BaseTest {

    /**
     * Токен доступа для авторизованных запросов
     */
    protected String accessToken;

    /**
     * Тестовый пользователь для выполнения запросов
     */
    protected User user;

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
}
