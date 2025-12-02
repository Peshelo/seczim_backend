package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum ControlCategory {
    PREVENTIVE("Preventive Control"),
    DETECTIVE("Detective Control"),
    CORRECTIVE("Corrective Control"),
    COMPENSATING("Compensating Control");

    private final String description;

    ControlCategory(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
