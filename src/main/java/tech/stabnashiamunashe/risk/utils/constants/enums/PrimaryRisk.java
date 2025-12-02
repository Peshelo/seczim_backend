package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum PrimaryRisk {
    STRATEGIC_RISK("Strategic Risk"),
    OPERATIONAL_RISK("Operational Risk"),
    PEOPLE_RISK("People Risk"),
    FINANCIAL_RISK("Financial Risk"),
    COMPLIANCE_RISK("Compliance Risk"),
    TECHNOLOGY_RISK("Technology Risk"),
    REPUTATIONAL_RISK("Reputational Risk"),
    CYBER_SECURITY_RISK("Cyber Security Risk"),
    MARKET_RISK("Market Risk"),
    CREDIT_RISK("Credit Risk"),
    LIQUIDITY_RISK("Liquidity Risk"),
    DATA_PRIVACY_RISK("Data Privacy Risk"),
    LEGAL_RISK("Legal Risk"),
    ENVIRONMENTAL_RISK("Environmental Risk"),
    NONE("None");

    private final String description;
    PrimaryRisk(String description) {
        this.description = description;
    }
}
