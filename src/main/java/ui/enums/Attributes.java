package ui.enums;


public enum Attributes {
    VALUE("value"),
    TYPE("type"),
    PLACEHOLDER("placeholder");

    private final String name;

    Attributes(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

