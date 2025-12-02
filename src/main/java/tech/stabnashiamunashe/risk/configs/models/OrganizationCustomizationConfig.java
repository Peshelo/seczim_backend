package tech.stabnashiamunashe.risk.configs.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import tech.stabnashiamunashe.risk.common.BaseEntity;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "organization_customization_configs")
public class OrganizationCustomizationConfig  extends BaseEntity {
    private String organizationName;
    private String logoUrl;
    private String primaryColor; // Hex code
    private String secondaryColor; // Hex code
    private String fontFamily; // e.g., "Arial, sans-serif"
    private String dateFormat; // e.g., "MM/dd/yyyy"
    private String timeZone; // e.g., "America/New_York"
    private String currencySymbol; // e.g., "$"
    private String address;
    private String contactEmail;
    private String contactPhone;
}
