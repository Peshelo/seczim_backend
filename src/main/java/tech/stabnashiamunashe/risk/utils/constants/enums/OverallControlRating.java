package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum OverallControlRating {
    UNACCEPTABLE("Unacceptable"),
    IMPROVEMENT_REQUIRED("Improvement Required"),
    ACCEPTABLE("Acceptable");

    private final String displayName;
    private final String colorCode;

    OverallControlRating(String displayName) {
        this.displayName = displayName;
        this.colorCode = getColorForRating(displayName);
    }

    private String getColorForRating(String rating) {
        switch (rating) {
            case "Acceptable": return "#28a745"; // Green
            case "Improvement Required": return "#ffc107"; // Yellow
            case "Unacceptable": return "#dc3545"; // Red
            default: return "#6c757d"; // Gray
        }
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getColorCode() {
        return colorCode;
    }
}