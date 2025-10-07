package ru.yandex.praktikum.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.praktikum.models.LoginRequest;
import ru.yandex.praktikum.models.User;

import static io.restassured.RestAssured.given;

/**
 * Класс для работы с API пользователей системы Stellar Burgers.
 * Содержит методы для регистрации, авторизации и удаления пользователей.
 */
public class UserApi {
    private static final String BASE_URL = "https://stellarburgers.nomoreparties.site/api";

    /**
     * Регистрирует нового пользователя в системе.
     *
     * @param user объект с данными пользователя (email, password, name)
     * @return ответ сервера с результатом регистрации
     */
    @Step("Регистрация пользователя")
    public static Response registerUser(User user) {
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(user)
                .when()
                .post("/auth/register");
    }

    /**
     * Выполняет авторизацию пользователя в системе.
     *
     * @param loginRequest объект с учетными данными (email, password)
     * @return ответ сервера с токенами авторизации
     */
    @Step("Авторизация пользователя")
    public static Response loginUser(LoginRequest loginRequest) {
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(loginRequest)
                .when()
                .post("/auth/login");
    }

    /**
     * Удаляет пользователя из системы.
     *
     * @param accessToken токен авторизации пользователя
     * @return ответ сервера с результатом удаления
     */
    @Step("Удаление пользователя")
    public static Response deleteUser(String accessToken) {
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .header("Authorization", accessToken)
                .when()
                .delete("/auth/user");
    }
}