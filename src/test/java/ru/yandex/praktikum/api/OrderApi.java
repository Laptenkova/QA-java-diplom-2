package ru.yandex.praktikum.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.praktikum.models.OrderRequest;

import static io.restassured.RestAssured.given;

/**
 * Класс для работы с API заказов системы Stellar Burgers.
 * Содержит методы для создания заказов с авторизацией и без.
 */
public class OrderApi {
    private static final String BASE_URL = "https://stellarburgers.nomoreparties.site/api";

    /**
     * Создает заказ без авторизации пользователя.
     *
     * @param orderRequest объект с данными заказа (ингредиенты)
     * @return ответ сервера с результатом создания заказа
     */
    @Step("Создание заказа БЕЗ авторизации")
    public static Response createOrderWithoutAuth(OrderRequest orderRequest) {
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(orderRequest)
                .when()
                .post("/orders");
    }

    /**
     * Создает заказ с авторизацией пользователя.
     *
     * @param orderRequest объект с данными заказа (ингредиенты)
     * @param accessToken  токен авторизации пользователя
     * @return ответ сервера с результатом создания заказа
     */
    @Step("Создание заказа С авторизацией")
    public static Response createOrderWithAuth(OrderRequest orderRequest, String accessToken) {
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .header("Authorization", accessToken)
                .body(orderRequest)
                .when()
                .post("/orders");
    }
}