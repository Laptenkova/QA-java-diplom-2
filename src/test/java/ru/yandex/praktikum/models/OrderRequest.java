package ru.yandex.praktikum.models;

import java.util.List;

/**
 * Модель данных для создания заказа в системе Stellar Burgers.
 * Содержит список идентификаторов ингредиентов для формирования бургера.
 * Используется для сериализации в JSON при отправке запросов к API заказов.
 */
public class OrderRequest {
    private final List<String> ingredients;

    /**
     * Конструктор для создания запроса на формирование заказа.
     *
     * @param ingredients список идентификаторов ингредиентов
     */
    public OrderRequest(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    /**
     * Возвращает список идентификаторов ингредиентов для заказа.
     *
     * @return список идентификаторов ингредиентов
     */
    public List<String> getIngredients() {
        return ingredients;
    }
}