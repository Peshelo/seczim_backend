package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum TertiaryRisk {

    DATA_BREACH("Data Breach"),
    SYSTEM_FAILURE("System Failure"),
    REGULATORY_NON_COMPLIANCE("Regulatory Non-Compliance"),
    SUPPLY_CHAIN_DISRUPTION("Supply Chain Disruption"),
    MARKET_VOLATILITY("Market Volatility"),
    REPUTATIONAL_DAMAGE("Reputational Damage"),
    OPERATIONAL_RISK("Operational Risk"),
    FINANCIAL_RISK("Financial Risk"),
    LEGAL_RISK("Legal Risk"),
    ENVIRONMENTAL_RISK("Environmental Risk"),
    CYBER_ATTACK("Cyber Attack"),
    NONE("None");

    private final String description;
    TertiaryRisk(String description) {
        this.description = description;
    }
}
