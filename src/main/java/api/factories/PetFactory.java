package api.factories;

import api.models.Pet;

import java.util.List;

public class PetFactory {
    public static Pet getDefaultPet() {
        return Pet.builder()
                .id(1L)
                .name("corgi")
                .status("available")
                .category(CategoryFactory.getDefaultCategory())
                .tags(List.of(TagFactory.getDefaultTag()))
                .photoUrls(List.of("https://example.com/photo.jpg"))
                .build();
    }

    public static Pet getWithoutNamePet() {
        return Pet.builder()
                .id(2L)
                .status("available")
                .build();
    }
}
