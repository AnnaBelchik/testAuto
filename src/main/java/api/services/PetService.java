package api.services;

import api.endpoints.PetEndpoints;
import api.models.Pet;

import java.util.List;

public class PetService extends BaseService {

    public Pet createPetWithValidData(Pet pet) {
        return post(PetEndpoints.PET, pet, 200)
                .as(Pet.class);
    }

    public Pet getPetById(long id) {
        return get(PetEndpoints.PET_BY_ID.formatted(id), 200)
                .as(Pet.class);
    }

    public Pet createPetWithInvalidData(Pet pet) {
        return post(PetEndpoints.PET, pet, 200)
                .as(Pet.class);
    }

    public List<Pet> findPetsByStatus(String status) {
        return get(PetEndpoints.PET_FIND_BY_STATUS + "?status=" + status, 200)
                .jsonPath()
                .getList("", Pet.class);
    }
}
