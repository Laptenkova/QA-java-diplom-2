package ru.yandex.praktikum.utils;

import ru.yandex.praktikum.models.User;

/**
 * Утилитный класс для генерации тестовых данных.
 * Содержит методы и константы для создания тестовых пользователей и ингредиентов.
 */
public class TestData {

    /**
     * Генерирует уникальный email для тестового пользователя.
     * Добавляет временную метку для обеспечения уникальности.
     *
     * @return уникальный email в формате "Ivanov_BurgerMaster_<timestamp>@mail.ru"
     */
    public static String generateUniqueEmail() {
        return "Ivanov_BurgerMaster_" + System.currentTimeMillis() + "@mail.ru";
    }

    /**
     * Возвращает валидный пароль для тестового пользователя.
     *
     * @return валидный пароль
     */
    public static String getValidPassword() {
        return "1234567";
    }

    /**
     * Возвращает имя для тестового пользователя.
     *
     * @return имя пользователя
     */
    public static String getUserName() {
        return "Иван";
    }

    /**
     * Создает уникального тестового пользователя с автоматически сгенерированным email.
     *
     * @return объект User с уникальными данными
     */
    public static User generateUniqueUser() {
        return new User(generateUniqueEmail(), getValidPassword(), getUserName());
    }

    /**
     * Валидный идентификатор первого ингредиента для тестов
     */
    public static final String VALID_INGREDIENT_1 = "61c0c5a71d1f82001bdaaa6d";

    /**
     * Валидный идентификатор второго ингредиента для тестов
     */
    public static final String VALID_INGREDIENT_2 = "61c0c5a71d1f82001bdaaa6f";

    /**
     * Невалидный хеш ингредиента для тестирования ошибок
     */
    public static final String INVALID_INGREDIENT_HASH = "invalid_hash_12345";
}