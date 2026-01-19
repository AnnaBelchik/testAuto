package api.tests;

import api.factories.PetFactory;
import api.models.Pet;
import api.services.PetService;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class PetStoreTests {

    PetService petService = new PetService();

    @Test
    private void createPetTest() {
        Pet expectedPet = PetFactory.defaultPet();
        petService.createPetWithValidData(expectedPet);
        Pet actualPet = petService.getPetById(expectedPet.getId());
        assertEquals(actualPet.getId(), expectedPet.getId());
        assertEquals(actualPet.getName(), expectedPet.getName());
        assertEquals(actualPet.getStatus(), expectedPet.getStatus());
        assertEquals(actualPet.getCategory().getName(), expectedPet.getCategory().getName());
        assertEquals(actualPet.getTags().size(), expectedPet.getTags().size());
        assertEquals(actualPet.getTags().get(0).getName(), expectedPet.getTags().get(0).getName());
        assertEquals(actualPet.getPhotoUrls().size(), expectedPet.getPhotoUrls().size());
    }

    @Test
    private void createInvalidPetTest() {
        Pet pet = PetFactory.withoutNamePet();
        petService.createPetWithInvalidData(pet);
    }
}