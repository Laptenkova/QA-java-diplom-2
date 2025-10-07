package ru.yandex.praktikum.apitests;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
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
    public void createOrderWithAuthAndIngredients_ShouldReturnSuccess() {
        User user = TestData.generateUniqueUser();
        Response registerResponse = UserApi.registerUser(user);
        accessToken = registerResponse.path("accessToken");

        OrderRequest orderRequest = new OrderRequest(
                List.of(TestData.VALID_INGREDIENT_1, TestData.VALID_INGREDIENT_2)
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
    public void createOrderWithoutAuthWithIngredients_ShouldReturnSuccess() {
        OrderRequest orderRequest = new OrderRequest(
                List.of(TestData.VALID_INGREDIENT_1)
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
    public void createOrderWithoutIngredients_ShouldReturn400() {
        OrderRequest orderRequest = new OrderRequest(Collections.emptyList());

        Response response = OrderApi.createOrderWithoutAuth(orderRequest);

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
    public void createOrderWithInvalidIngredientHash_ShouldReturn500() {
        OrderRequest orderRequest = new OrderRequest(
                List.of(TestData.INVALID_INGREDIENT_HASH)
        );

        Response response = OrderApi.createOrderWithoutAuth(orderRequest);

        assertEquals("Статус код должен быть 500", SC_INTERNAL_SERVER_ERROR, response.statusCode());
    }
}