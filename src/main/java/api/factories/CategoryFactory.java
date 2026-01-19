package api.factories;

import api.models.Category;

public class CategoryFactory {
    public static Category defaultCategory() {
        return Category.builder()
                .id(1L)
                .name("dog")
                .build();
    }
}
