package ru.yandex.praktikum.apitests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.api.OrderApi;
import ru.yandex.praktikum.api.UserApi;
import ru.yandex.praktikum.models.OrderRequest;
import ru.yandex.praktikum.models.User;
import ru.yandex.praktikum.utils.TestData;

import java.util.Collections;
import java.util.List;

import static org.apache.http.HttpStatus.*;
import static org.junit.Assert.*;

/**
 * Тестовый класс для проверки функциональности создания заказов.
 * Содержит тесты для различных сценариев создания заказа через API.
 */
@DisplayName("Тесты создания заказа")
public class OrderCreationTest {

    private String accessToken;
    private User user;

    /**
     * Подготовка тестовых данных перед каждым тестом.
     * Создает пользователя для тестов, где требуется авторизация.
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
     * Тестирует успешное создание заказа с авторизацией и ингредиентами.
     * Проверяет статус код 200 и наличие обязательных полей в ответе.
     */
    @Test
    @DisplayName("Создание заказа с авторизацией и ингредиентами")
    @Description("Создание заказа авторизованным пользователем с ингредиентами: должен вернуться статус 200 и данные заказа")
    public void createOrderWithAuthAndIngredientsShouldReturnSuccess() {
        OrderRequest orderRequest = new OrderRequest(
                List.of(TestData.BUN_INGREDIENT, TestData.FILLING_INGREDIENT)
        );

        Response response = OrderApi.createOrderWithAuth(orderRequest, accessToken);

        assertEquals("Статус код должен быть 200", SC_OK, response.statusCode());
        assertTrue("Поле success должно быть true", response.path("success"));
        assertNotNull("Название бургера не должно быть null", response.path("name"));
        assertNotNull("Номер заказа не должен быть null", response.path("order.number"));
    }

    /**
     * Тестирует успешное создание заказа без авторизации с ингредиентами.
     * Проверяет статус код 200 и успешное выполнение операции.
     */
    @Test
    @DisplayName("Создание заказа без авторизации с ингредиентами")
    @Description("Создание заказа без авторизации с ингредиентами: должен вернуться статус 200 и успешный результат")
    public void createOrderWithoutAuthWithIngredientsShouldReturnSuccess() {
        OrderRequest orderRequest = new OrderRequest(
                List.of(TestData.BUN_INGREDIENT)
        );

        Response response = OrderApi.createOrderWithoutAuth(orderRequest);

        assertEquals("Статус код должен быть 200", SC_OK, response.statusCode());
        assertTrue("Поле success должно быть true", response.path("success"));
    }

    /**
     * Тестирует создание заказа без ингредиентов.
     * Проверяет возврат ошибки 400 с соответствующим сообщением.
     */
    @Test
    @DisplayName("Создание заказа без ингредиентов")
    @Description("Создание заказа без ингредиентов: должна вернуться ошибка 400 с сообщением о необходимости ингредиентов")
    public void createOrderWithoutIngredientsShouldReturn400() {
        OrderRequest orderRequest = new OrderRequest(Collections.emptyList());

        Response response = OrderApi.createOrderWithAuth(orderRequest, accessToken);

        assertEquals("Статус код должен быть 400", SC_BAD_REQUEST, response.statusCode());
        assertFalse("Поле success должно быть false", response.path("success"));
        assertEquals("Сообщение об ошибке должно совпадать", "Ingredient ids must be provided", response.path("message"));
    }

    /**
     * Тестирует создание заказа с неверным хешем ингредиентов.
     * Проверяет возврат ошибки 500 при передаче невалидных данных ингредиентов.
     */
    @Test
    @DisplayName("Создание заказа с неверным хешем ингредиентов")
    @Description("Создание заказа с неверным хешем ингредиентов: должна вернуться серверная ошибка 500")
    public void createOrderWithInvalidIngredientHashShouldReturn500() {
        OrderRequest orderRequest = new OrderRequest(
                List.of(TestData.INVALID_INGREDIENT_HASH)
        );

        Response response = OrderApi.createOrderWithAuth(orderRequest, accessToken);

        assertEquals("Статус код должен быть 500", SC_INTERNAL_SERVER_ERROR, response.statusCode());
    }
}