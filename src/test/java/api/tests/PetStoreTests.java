package api.tests;

import api.builders.CategoryBuilder;
import api.builders.PetBuilder;
import api.models.Pet;
import api.services.PetService;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.collection.IsCollectionWithSize.hasSize;
import static org.hamcrest.core.IsEqual.equalTo;

public class PetStoreTests {

    PetService petService = new PetService();

    @Test
    private void createPetTest() {
        Pet expectedPet = new PetBuilder().build();
        petService.createPetWithValidData(expectedPet);
        Pet actualPet = petService.getPetById(expectedPet.getId());
        assertThat(actualPet.getId(), equalTo(expectedPet.getId()));
        assertThat(actualPet.getName(), equalTo(expectedPet.getName()));
        assertThat(actualPet.getStatus(), equalTo(expectedPet.getStatus()));
        assertThat(actualPet.getCategory().getName(),
                equalTo(expectedPet.getCategory().getName()));
        assertThat(actualPet.getTags(), hasSize(expectedPet.getTags().size()));
        assertThat(actualPet.getTags().getFirst().getName(),
                equalTo(expectedPet.getTags().getFirst().getName()));
        assertThat(actualPet.getPhotoUrls(),
                hasSize(expectedPet.getPhotoUrls().size()));
    }

    @Test
    private void createInvalidPetTest() {
        Pet pet = new PetBuilder().withCategory(new CategoryBuilder().withName(null).build()).build();
        petService.createPetWithInvalidData(pet);
    }
}