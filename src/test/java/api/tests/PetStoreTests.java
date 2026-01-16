package api.tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.collection.IsCollectionWithSize.hasSize;
import static org.hamcrest.core.IsEqual.equalTo;

public class PetStoreTests {

    @Test
    public void addPetWithValidDataTest() {
        given()
                .baseUri("https://petstore.swagger.io/")
                .header("Content-Type", "application/json")
                .body("""
                        {
                          "id": 222,
                          "category": {
                            "id": 1,
                            "name": "dog"
                          },
                          "name": "corgi",
                          "photoUrls": [
                            "https://images.unsplash.com/photo-1537151608828-ea2b11777ee8?q=80&w=1988&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA=="
                          ],
                          "tags": [
                            {
                              "id": 1,
                              "name": "#dog"
                            }
                          ],
                          "status": "available"
                        }
                        """)
                .when()
                .post("/v2/pet")
                .then()
                .statusCode(200)
                .body("id", equalTo(222))
                .body("name", equalTo("corgi"))
                .body("status", equalTo("available"))
                .body("category.id", equalTo(1))
                .body("category.name", equalTo("dog"))
                .body("photoUrls", hasSize(1))
                .body("photoUrls[0]", equalTo("https://images.unsplash.com/photo-1537151608828-ea2b11777ee8?q=80&w=1988&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA=="))
                .body("tags", hasSize(1))
                .body("tags[0].id", equalTo(1))
                .body("tags[0].name", equalTo("#dog"));
    }

    @Test
    public void addPetWithInvalidDataTest() {
        given()
                .baseUri("https://petstore.swagger.io/")
                .header("Content-Type", "application/json")
                .body("""
                        {
                          "id": text,
                          "category": {
                            "id": 1,
                            "name": "dog"
                          },
                          "name": "corgi",
                          "photoUrls": [
                            "https://images.unsplash.com/photo-1537151608828-ea2b11777ee8?q=80&w=1988&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA=="
                          ],
                          "tags": [
                            {
                              "id": 1,
                              "name": "#dog"
                            }
                          ],
                          "status": "available"
                        }
                        """)
                .when()
                .post("/v2/pet")
                .then()
                .statusCode(400)
                .body("message",equalTo("bad input"));
    }
}
