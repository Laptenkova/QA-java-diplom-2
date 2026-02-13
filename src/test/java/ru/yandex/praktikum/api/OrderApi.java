package ru.yandex.praktikum.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.praktikum.models.OrderRequest;

import static io.restassured.RestAssured.given;

/**
 * Класс для работы с API заказов системы Stellar Burgers.
 */
public class OrderApi extends RestAssuredConfig {

    /**
     * Создает заказ без авторизации пользователя.
     */
    @Step("Создание заказа БЕЗ авторизации")
    public static Response createOrderWithoutAuth(OrderRequest orderRequest) {
        return given()
                .spec(baseSpec()) // ← используем общую спецификацию
                .body(orderRequest)
                .when()
                .post(Endpoints.ORDERS);
    }

    /**
     * Создает заказ с авторизацией пользователя.
     */
    @Step("Создание заказа С авторизацией")
    public static Response createOrderWithAuth(OrderRequest orderRequest, String accessToken) {
        return given()
                .spec(baseSpec()) // ← используем общую спецификацию
                .header("Authorization", accessToken)
                .body(orderRequest)
                .when()
                .post(Endpoints.ORDERS);
    }
}