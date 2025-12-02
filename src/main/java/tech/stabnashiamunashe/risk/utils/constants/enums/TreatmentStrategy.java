package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum TreatmentStrategy {
    ACCEPT("Accept - Acknowledge and monitor the risk"),
    MITIGATE("Mitigate - Reduce likelihood or impact"),
    TRANSFER("Transfer - Shift risk to third party"),
    AVOID("Avoid - Eliminate the risk by changing activities"),
    ESCALATE("Escalate - Elevate to higher authority"),
    SHARE("Share - Distribute risk among multiple parties");

    private final String description;

    TreatmentStrategy(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}