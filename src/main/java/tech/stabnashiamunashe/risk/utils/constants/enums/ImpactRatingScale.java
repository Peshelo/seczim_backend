package tech.stabnashiamunashe.risk.utils.constants.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ImpactRatingScale {
    REPUTATIONAL("Reputational Impact"),
    FINANCIAL("Financial Impact"),
    SERVICE_DELIVERY("Service Delivery Impact"),

    REGULATORY("Regulatory Impact");

    @JsonCreator
    public static ImpactRatingScale fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return ImpactRatingScale.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null; // or throw a more specific exception
        }
    }

    @JsonValue
    public String toValue() {
        return this.name();
    }

    private final String description;
    ImpactRatingScale(String description) {
        this.description = description;
    }

}
