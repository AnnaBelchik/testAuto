package api.services;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BaseService {
    public static final String BASE_URL = "https://petstore.swagger.io/v2";

    protected Response get(String url, int expectedStatus) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .when()
                .get(url)
                .then()
                .statusCode(expectedStatus)
                .extract().response();
    }

    protected Response post(String url, Object body, int expectedStatus) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post(url)
                .then()
                .statusCode(expectedStatus)
                .extract().response();
    }

    protected Response put(String url, Object body, int expectedStatus) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put(url)
                .then()
                .statusCode(expectedStatus)
                .extract().response();
    }

    protected Response delete(String url, int expectedStatus) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .when()
                .delete(url)
                .then()
                .statusCode(expectedStatus)
                .extract().response();
    }
}
