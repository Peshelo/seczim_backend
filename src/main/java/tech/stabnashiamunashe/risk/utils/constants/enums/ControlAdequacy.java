package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum ControlAdequacy {
    INADEQUATE("Inadequate"),
    ADEQUATE("Adequate");

    private final String displayName;

    ControlAdequacy(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}