package api.services;

import api.endpoints.BaseEndpoint;
import api.endpoints.PetEndpoints;
import api.models.Pet;

import static io.restassured.RestAssured.given;

public class PetService {
    public void createPetWithValidData(Pet pet) {
        given()
                .baseUri(BaseEndpoint.BASE_URL)
                .header(BaseEndpoint.CONTENT_TYPE_HEADER, BaseEndpoint.CONTENT_TYPE_JSON)
                .body(pet)
                .when()
                .post(PetEndpoints.PET)
                .then()
                .statusCode(200);
    }

    public Pet getPetById(long id) {
        return given()
                .baseUri(BaseEndpoint.BASE_URL)
                .when()
                .get(PetEndpoints.PET_BY_ID, id)
                .then()
                .statusCode(200)
                .extract().as(Pet.class);
    }

    public void createPetWithInvalidData(Pet pet) {
        given()
                .baseUri(BaseEndpoint.BASE_URL)
                .header(BaseEndpoint.CONTENT_TYPE_HEADER, BaseEndpoint.CONTENT_TYPE_JSON)
                .body(pet)
                .when()
                .post(PetEndpoints.PET)
                .then()
                .statusCode(200);
    }
}
