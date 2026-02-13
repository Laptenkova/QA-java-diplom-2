package ru.yandex.praktikum.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.praktikum.models.LoginRequest;
import ru.yandex.praktikum.models.User;

import static io.restassured.RestAssured.given;

/**
 * Класс для работы с API пользователей системы Stellar Burgers.
 */
public class UserApi extends RestAssuredConfig {

    /**
     * Регистрирует нового пользователя в системе.
     */
    @Step("Регистрация пользователя")
    public static Response registerUser(User user) {
        return given()
                .spec(baseSpec()) // ← используем общую спецификацию
                .body(user)
                .when()
                .post(Endpoints.REGISTER);
    }

    /**
     * Выполняет авторизацию пользователя в системе.
     */
    @Step("Авторизация пользователя")
    public static Response loginUser(LoginRequest loginRequest) {
        return given()
                .spec(baseSpec()) // ← используем общую спецификацию
                .body(loginRequest)
                .when()
                .post(Endpoints.LOGIN);
    }

    /**
     * Удаляет пользователя из системы.
     */
    @Step("Удаление пользователя")
    public static Response deleteUser(String accessToken) {
        return given()
                .spec(baseSpec()) // ← используем общую спецификацию
                .header("Authorization", accessToken)
                .when()
                .delete(Endpoints.USER);
    }
}