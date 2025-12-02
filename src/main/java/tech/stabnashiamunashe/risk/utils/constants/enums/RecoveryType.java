package tech.stabnashiamunashe.risk.utils.constants.enums;

import lombok.Getter;

@Getter
public enum RecoveryType {
    INSURANCE("Insurance Recovery"),
    LEGAL("Legal Recovery"),
    DIRECT("Direct Recovery"),
    PARTIAL("Partial Recovery"),
    WRITE_OFF("Write-off"),
    PENDING("Pending Recovery"),
    NOT_APPLICABLE("Not Applicable");

    private final String displayName;

    RecoveryType(String displayName) {
        this.displayName = displayName;
    }

}