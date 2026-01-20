package api.factories;

import api.models.Category;

public class CategoryFactory {
    public static Category getDefaultCategory() {
        return Category.builder()
                .id(1L)
                .name("dog")
                .build();
    }
}
