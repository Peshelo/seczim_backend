package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum ControlEffectiveness {
    FULLY_ACHIEVED("Fully achieved"),
    PARTIALLY_ACHIEVED("Partially achieved"),
    NOT_ACHIEVED("Not achieved");

    private final String displayName;

    ControlEffectiveness(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}