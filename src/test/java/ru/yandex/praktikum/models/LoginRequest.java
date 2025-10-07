package ru.yandex.praktikum.models;

/**
 * Модель данных для запроса авторизации пользователя в системе Stellar Burgers.
 * Содержит учетные данные пользователя: email и password.
 * Используется для сериализации в JSON при отправке запросов к API авторизации.
 */
public class LoginRequest {
    private final String email;
    private final String password;

    /**
     * Конструктор для создания запроса на авторизацию.
     *
     * @param email    электронная почта пользователя
     * @param password пароль пользователя
     */
    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    /**
     * Возвращает электронную почту пользователя.
     *
     * @return email пользователя
     */
    public String getEmail() {
        return email;
    }

    /**
     * Возвращает пароль пользователя.
     *
     * @return пароль пользователя
     */
    public String getPassword() {
        return password;
    }
}