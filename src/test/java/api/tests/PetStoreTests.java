package api.tests;

import api.factories.PetFactory;
import api.models.Pet;
import api.services.PetService;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;

public class PetStoreTests {

    PetService petService = new PetService();

    @DataProvider(name = "statuses")
    public Object[][] statuses() {
        return new Object[][]{
                {"available"},
                {"pending"},
                {"sold"}
        };
    }

    @Test
    private void createPetTest() {
        Pet expectedPet = PetFactory.getDefaultPet();
        Pet actualPet = petService.createPetWithValidData(expectedPet);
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
        Pet pet = PetFactory.getWithoutNamePet();
        petService.createPetWithInvalidData(pet);
    }

    @Test(dataProvider = "statuses")
    public void findPetsByStatusTest(String status) {
        List<Pet> pets = petService.findPetsByStatus(status);

        for (Pet pet : pets) {
            assertEquals(pet.getStatus(), status);
        }
    }
}