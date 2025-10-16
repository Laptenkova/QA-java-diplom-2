package ru.yandex.praktikum.api;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.BeforeClass;

/**
 * Класс для централизованной конфигурации RestAssured
 */
public class RestAssuredConfig {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api";

    protected static RequestSpecification baseSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setContentType(ContentType.JSON)
                .build();
    }

    /**
     * Инициализация RestAssured для всех тестов
     */
    @BeforeClass
    public static void globalSetup() {
        RestAssured.requestSpecification = baseSpec();
    }
}