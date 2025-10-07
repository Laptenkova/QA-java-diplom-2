package ru.yandex.praktikum.models;

/**
 * Модель данных пользователя для регистрации и авторизации в системе Stellar Burgers.
 * Содержит обязательные поля: email, password и name.
 * Используется для сериализации в JSON при отправке запросов к API.
 */
public class User {
    private final String email;
    private final String password;
    private final String name;

    /**
     * Конструктор для создания объекта пользователя.
     *
     * @param email    электронная почта пользователя
     * @param password пароль пользователя
     * @param name     имя пользователя
     */
    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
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

    /**
     * Возвращает имя пользователя.
     *
     * @return имя пользователя
     */
    public String getName() {
        return name;
    }
}