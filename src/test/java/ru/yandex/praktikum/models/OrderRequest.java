package ru.yandex.praktikum.models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * Модель данных для создания заказа в системе Stellar Burgers.
 * Содержит список идентификаторов ингредиентов для формирования бургера.
 * Используется для сериализации в JSON при отправке запросов к API заказов.
 */
@Data
@AllArgsConstructor
public class OrderRequest {
    private List<String> ingredients;
}