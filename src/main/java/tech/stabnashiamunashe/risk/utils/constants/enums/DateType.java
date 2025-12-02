package tech.stabnashiamunashe.risk.utils.constants.enums;

/**
 * Types of dates that can be retargeted
 */
public enum DateType {
    REVIEW_DATE("Review Date"),
    ASSESSMENT_DATE("Assessment Date"),
    CLOSURE_DATE("Closure Date"),
    TARGET_DATE("Target Date"),
    IMPLEMENTATION_DATE("Implementation Date");

    private final String displayName;

    DateType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}