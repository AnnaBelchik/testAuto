package api.factories;

import api.models.Tag;

public class TagFactory {
    public static Tag defaultTag() {
        return Tag.builder()
                .id(1L)
                .name("#dog")
                .build();
    }
}
