package api.builders;

import api.models.Category;
import api.models.Pet;
import api.models.Tag;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PetBuilder {
    private Long id = 1L;
    private String name = "corgi";
    private String status = "available";
    private Category category = new CategoryBuilder().build();
    private List<Tag> tags = List.of(new TagBuilder().build());
    private List<String> photoUrls = List.of("photo.jpg");

    public PetBuilder withId(Long id) {
        this.id = id;
        return this;
    }

    public PetBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public PetBuilder withStatus(String status) {
        this.status = status;
        return this;
    }

    public PetBuilder withCategory(Category category) {
        this.category = category;
        return this;
    }

    public PetBuilder withTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public PetBuilder withPhotoUrls(List<String> photoUrls) {
        this.photoUrls = photoUrls;
        return this;
    }

    public Pet build() {
        Pet pet = new Pet();
        pet.setId(id);
        pet.setName(name);
        pet.setStatus(status);
        pet.setCategory(category);
        pet.setTags(tags);
        pet.setPhotoUrls(photoUrls);
        return pet;
    }
}
