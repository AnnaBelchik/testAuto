package api.services;

import api.endpoints.PetEndpoints;
import api.models.Pet;

public class PetService extends BaseService {

    public void createPetWithValidData(Pet pet) {
        post(PetEndpoints.PET, pet, 200);
    }

    public Pet getPetById(long id) {
        return get(PetEndpoints.PET_BY_ID.formatted(id), 200)
                .as(Pet.class);
    }

    public void createPetWithInvalidData(Pet pet) {
        post(PetEndpoints.PET, pet, 200);
    }
}
