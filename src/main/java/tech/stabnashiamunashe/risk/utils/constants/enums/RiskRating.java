package tech.stabnashiamunashe.risk.utils.constants.enums;

import lombok.Getter;

@Getter
public enum RiskRating {
    NEGLIGIBLE("Negligible", "#6c757d", 1),
    LOW("Low", "#28a745", 2),
    MODERATE("Moderate", "#17a2b8", 3),
    HIGH("High", "#dc3545", 4),
    CRITICAL("Critical", "#6c757d", 5);

    private final String displayName;
    private final String colorCode;
    private final int severityLevel;

    RiskRating(String displayName, String colorCode, int severityLevel) {
        this.displayName = displayName;
        this.colorCode = colorCode;
        this.severityLevel = severityLevel;
    }

    public static RiskRating fromString(String text) {
        for (RiskRating rating : RiskRating.values()) {
            if (rating.name().equalsIgnoreCase(text)) {
                return rating;
            }
        }
        return null;
    }
}
