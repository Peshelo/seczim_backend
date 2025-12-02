package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum Currency {

    USD("United States Dollar"),
    EUR("Euro"),
    GBP("British Pound Sterling"),
    JPY("Japanese Yen"),
    AUD("Australian Dollar"),
    CAD("Canadian Dollar"),
    CHF("Swiss Franc"),
    CNY("Chinese Yuan Renminbi"),
    SEK("Swedish Krona"),
    NZD("New Zealand Dollar"),

    ZIG("Zimbabwean Dollar"),
    SZL("Swazi Lilangeni"),
    ZAR("South African Rand"),

    MZN("Mozambican Metical"),

    BWP("Botswana Pula"),
    NAD("Namibian Dollar");



    private final String description;

    Currency(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
