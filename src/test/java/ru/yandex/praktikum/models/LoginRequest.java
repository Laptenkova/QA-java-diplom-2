package ru.yandex.praktikum.models;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Модель данных для запроса авторизации пользователя в системе Stellar Burgers.
 * Содержит учетные данные пользователя: email и password.
 * Используется для сериализации в JSON при отправке запросов к API авторизации.
 */
@Data
@AllArgsConstructor
public class LoginRequest {
    private String email;
    private String password;
}