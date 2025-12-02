package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum SecondaryRisk {

    GOVERNANCE_RISK("Governance Risk"),

        GORVANANCE_RISK("Governance Risk"),

    FINANCIAL_REPORTING_RISK("Financial Reporting Risk"),

    CAPITAL_ADEQUACY_RISK("Capital Adequacy Risk"),
    MARKET_RISK("Market Risk"),
    EARNINGS_RISK("Earnings Risk"),
    TAXATION_RISK("Taxation Risk"),
    NEW_RISK("New Risk"),
    REGULATORY_RISK("Regulatory Risk"),
    REPEATING_RISK("Reputation Risk"),

    REPEAT_RISK("Repeat Risk"),

    CLIMATE_RELATED_FINANCIAL_RISK("Climate-Related Financial Risk"),

    KEY_RISK("Key Risk"),

    NONE("None"),
    STRATEGIC_EXECUTION_RISK("Strategic Execution Risk");

    private final String description;
    SecondaryRisk(String description) {
        this.description = description;
    }
}
