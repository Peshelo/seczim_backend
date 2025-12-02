package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum Nationality {
    ZIMBABWEAN("Zimbabwean"),
    SOUTH_AFRICAN("South African"),
    BRITISH("British"),
    AMERICAN("American"),
    CHINESE("Chinese"),
    INDIAN("Indian"),
    NIGERIAN("Nigerian"),
    KENYAN("Kenyan"),
    BOTSWANAN("Botswanan"),
    MOZAMBICAN("Mozambican"),
    ZAMBIAN("Zambian"),
    OTHER("Other");

    private final String displayName;

    Nationality(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}