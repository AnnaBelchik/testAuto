package api.factories;

import api.models.Pet;

import java.util.List;

public class PetFactory {
    public static Pet defaultPet() {
        return Pet.builder()
                .id(1L)
                .name("corgi")
                .status("available")
                .category(CategoryFactory.defaultCategory())
                .tags(List.of(TagFactory.defaultTag()))
                .photoUrls(List.of("https://example.com/photo.jpg"))
                .build();
    }

    public static Pet withoutNamePet() {
        return Pet.builder()
                .id(2L)
                .status("available")
                .build();
    }
}
