package ru.yandex.praktikum.utils;

import net.datafaker.Faker;
import ru.yandex.praktikum.models.User;

import java.util.Locale;

/**
 * Утилитный класс для генерации тестовых данных.
 * Содержит методы и константы для создания тестовых пользователей и ингредиентов.
 */
public class TestData {
    private static final Faker faker = new Faker(new Locale("ru"));

    /**
     * Генерирует уникальный email для тестового пользователя.
     *
     * @return уникальный email
     */
    public static String generateUniqueEmail() {
        return faker.internet().emailAddress();
    }

    /**
     * Возвращает валидный пароль для тестового пользователя.
     *
     * @return валидный пароль
     */
    public static String getValidPassword() {
        return faker.internet().password(8, 12, true, true, true);
    }

    /**
     * Возвращает имя для тестового пользователя.
     *
     * @return имя пользователя
     */
    public static String getUserName() {
        return faker.name().firstName();
    }

    /**
     * Создает уникального тестового пользователя с автоматически сгенерированными данными.
     *
     * @return объект User с уникальными данными
     */
    public static User generateUniqueUser() {
        return new User(generateUniqueEmail(), getValidPassword(), getUserName());
    }

    /**
     * Идентификатор булки для тестов
     */
    public static final String BUN_INGREDIENT = "61c0c5a71d1f82001bdaaa6d";

    /**
     * Идентификатор начинки для тестов
     */
    public static final String FILLING_INGREDIENT = "61c0c5a71d1f82001bdaaa6f";

    /**
     * Невалидный хеш ингредиента для тестирования ошибок
     */
    public static final String INVALID_INGREDIENT_HASH = "invalid_hash_12345";
}