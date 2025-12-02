package tech.stabnashiamunashe.risk.utils.constants.enums;

/**
 * Types of risk transfer mechanisms
 */
public enum TransferType {
    INSURANCE("Insurance"),
    THIRD_PARTY_CONTRACT("Third Party Contract"),
    BUSINESS_UNIT("Business Unit Transfer"),
    OUTSOURCING("Outsourcing"),
    HEDGING("Financial Hedging"),
    JOINT_VENTURE("Joint Venture"),
    OTHER("Other");

    private final String displayName;

    TransferType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}