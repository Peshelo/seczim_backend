package tech.stabnashiamunashe.risk.utils.constants.enums;

import lombok.Getter;

@Getter
public enum ImpactType {
    DIRECT("Direct"),
    INDIRECT("Indirect"),
    OPERATIONAL("Operational"),
    REPUTATIONAL("Reputational"),
    REGULATORY("Regulatory"),
    CUSTOMER("Customer"),
    NEAR_MISS("Near Miss");

    private final String displayName;

    ImpactType(String displayName) {
        this.displayName = displayName;
    }

}
