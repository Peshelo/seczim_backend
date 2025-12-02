package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum EscalationLevel {
    RISK_OWNER("Risk Owner"),
    RISK_MANAGER("Risk Manager"),
    CRO("Chief Risk Officer"),
    EXECUTIVE("Executive Committee");

    private final String displayName;

    EscalationLevel(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
