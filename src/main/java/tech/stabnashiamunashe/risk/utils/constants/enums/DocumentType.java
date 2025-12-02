package tech.stabnashiamunashe.risk.utils.constants.enums;

public enum DocumentType {
    // Incorporation and Registration Documents
    CERTIFICATE_OF_INCORPORATION("Certificate of Incorporation", true),
    MEMORANDUM_AND_ARTICLES_OF_ASSOCIATION("Memorandum & Articles of Association", true),
    BUSINESS_REGISTRATION_CERTIFICATE("Business Registration Certificate", true),
    TAX_REGISTRATION_CERTIFICATE("Tax Registration Certificate", true),
    VAT_REGISTRATION_CERTIFICATE("VAT Registration Certificate", false),

    // Tax and Compliance Documents
    TAX_CLEARANCE_CERTIFICATE("Tax Clearance Certificate", true),
    PAYE_CLEARANCE_CERTIFICATE("PAYE Clearance Certificate", false),
    ZIMRA_CERTIFICATE("ZIMRA Compliance Certificate", true),

    // Regulatory and License Documents
    SECZIM_REGISTRATION_CERTIFICATE("SECZim Registration Certificate", true),
    FINANCIAL_SERVICES_LICENSE("Financial Services License", true),
    BROKER_DEALER_LICENSE("Broker-Dealer License", false),
    INVESTMENT_ADVISOR_LICENSE("Investment Advisor License", false),

    // Financial Documents
    AUDITED_FINANCIAL_STATEMENTS("Audited Financial Statements (3 Years)", true),
    MANAGEMENT_ACCOUNTS("Management Accounts (Last 12 Months)", false),
    BANK_CONFIRMATION_LETTER("Bank Confirmation Letter", false),
    PROOF_OF_CAPITAL("Proof of Capital Adequacy", true),

    // Key Personnel Documents
    DIRECTORS_CV("CVs of Directors", true),
    KEY_MANAGEMENT_CV("CVs of Key Management Personnel", true),
    PROFESSIONAL_QUALIFICATIONS("Professional Qualifications", true),
    ID_AND_PROOF_OF_RESIDENCE("ID & Proof of Residence - Directors", true),
    POLICE_CLEARANCE_CERTIFICATES("Police Clearance Certificates", true),
    DECLARATION_OF_NO_CRIMINAL_RECORD("Declaration of No Criminal Record", true),
    PEP_DECLARATION_FORM("PEP Declaration Form", true),

    // Compliance and Operational Documents
    COMPLIANCE_MANUAL("Compliance Manual", true),
    AML_CFT_POLICY("AML/CFT Policy", true),
    CODE_OF_CONDUCT("Code of Conduct & Ethics", true),
    INTERNAL_CONTROLS_MANUAL("Internal Controls Manual", true),
    RISK_MANAGEMENT_FRAMEWORK("Risk Management Framework", true),
    BUSINESS_CONTINUITY_PLAN("Business Continuity Plan", true),
    DISASTER_RECOVERY_PLAN("Disaster Recovery Plan", false),

    // Business Operations Documents
    BUSINESS_PLAN("Business Plan (5 Years)", true),
    ORGANIZATIONAL_STRUCTURE("Organizational Structure Chart", true),
    PREMISES_LEASE_AGREEMENT("Premises Lease Agreement", true),
    PREMISES_PHOTOS("Premises Photos", false),
    IT_INFRASTRUCTURE_DOCUMENT("IT Infrastructure Document", true),
    DATA_PROTECTION_POLICY("Data Protection Policy", true),
    CLIENT_COMPLAINTS_PROCEDURE("Client Complaints Procedure", true),

    // Insurance Documents
    PROFESSIONAL_INDEMNITY_INSURANCE("Professional Indemnity Insurance", false),
    PUBLIC_LIABILITY_INSURANCE("Public Liability Insurance", false),
    FIDELITY_INSURANCE("Fidelity Insurance", false),

    // Client Agreement Documents
    CLIENT_AGREEMENT_TEMPLATE("Client Agreement Template", true),
    TERMS_OF_BUSINESS("Terms of Business", true),
    CLIENT_RISK_PROFILE_TEMPLATE("Client Risk Profile Template", true),
    SUITABILITY_ASSESSMENT_FORM("Suitability Assessment Form", true),

    // Additional Regulatory Documents
    ANTI_MONEY_LAUNDERING_PROGRAM("Anti-Money Laundering Program", true),
    COUNTER_FINANCING_TERRORISM_PROGRAM("Counter Financing of Terrorism Program", true),
    SANCTIONS_COMPLIANCE_PROGRAM("Sanctions Compliance Program", true),
    WHISTLEBLOWER_POLICY("Whistleblower Policy", true),
    CONFLICT_OF_INTEREST_POLICY("Conflict of Interest Policy", true),

    // IT and Security Documents
    CYBER_SECURITY_POLICY("Cyber Security Policy", true),
    IT_SECURITY_AUDIT_REPORT("IT Security Audit Report", false),
    DATA_BACKUP_POLICY("Data Backup Policy", true),
    SYSTEM_DISASTER_RECOVERY_TEST_REPORT("System Disaster Recovery Test Report", false),

    // Training Documents
    STAFF_TRAINING_RECORDS("Staff Training Records", false),
    AML_CFT_TRAINING_CERTIFICATES("AML/CFT Training Certificates", true),
    COMPLIANCE_TRAINING_MATERIALS("Compliance Training Materials", false),

    // Previous Regulatory Documents (if applicable)
    PREVIOUS_REGULATORY_APPROVALS("Previous Regulatory Approvals", false),
    PAST_AUDIT_REPORTS("Past Audit Reports (3 Years)", false),
    REGULATORY_CORRESPONDENCE("Regulatory Correspondence", false),

    // Shareholding Structure
    SHAREHOLDER_REGISTER("Shareholder Register", true),
    SHARE_CERTIFICATES("Share Certificates", false),
    SHAREHOLDER_AGREEMENTS("Shareholder Agreements", false),

    // Related Party Documents
    RELATED_PARTY_DISCLOSURES("Related Party Disclosures", true),
    GROUP_STRUCTURE_DIAGRAM("Group Structure Diagram", false),

    // International Operations (if applicable)
    FOREIGN_REGISTRATION_CERTIFICATES("Foreign Registration Certificates", false),
    FOREIGN_LICENSE_COPIES("Foreign License Copies", false),
    CROSS_BORDER_AGREEMENTS("Cross-Border Agreements", false),

    // Other Supporting Documents
    MARKET_RESEARCH_REPORT("Market Research Report", false),
    COMPETITOR_ANALYSIS("Competitor Analysis", false),
    MARKETING_MATERIALS("Marketing Materials", false),
    CLIENT_ONBOARDING_FORMS("Client Onboarding Forms", true),
    OTHER("Other Supporting Documents", false);

    private final String displayName;
    private final boolean required;

    DocumentType(String displayName, boolean required) {
        this.displayName = displayName;
        this.required = required;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isRequired() {
        return required;
    }

    /**
     * Get required document types for initial SMI registration
     */
    public static DocumentType[] getRequiredForRegistration() {
        return java.util.Arrays.stream(values())
                .filter(DocumentType::isRequired)
                .toArray(DocumentType[]::new);
    }

    /**
     * Get optional document types
     */
    public static DocumentType[] getOptionalDocuments() {
        return java.util.Arrays.stream(values())
                .filter(doc -> !doc.isRequired())
                .toArray(DocumentType[]::new);
    }

    /**
     * Get document types by category
     */
    public static DocumentType[] getByCategory(String category) {
        return switch (category.toLowerCase()) {
            case "incorporation" -> new DocumentType[] {
                    CERTIFICATE_OF_INCORPORATION,
                    MEMORANDUM_AND_ARTICLES_OF_ASSOCIATION,
                    BUSINESS_REGISTRATION_CERTIFICATE,
                    TAX_REGISTRATION_CERTIFICATE
            };
            case "financial" -> new DocumentType[] {
                    AUDITED_FINANCIAL_STATEMENTS,
                    PROOF_OF_CAPITAL,
                    BANK_CONFIRMATION_LETTER,
                    MANAGEMENT_ACCOUNTS
            };
            case "personnel" -> new DocumentType[] {
                    DIRECTORS_CV,
                    KEY_MANAGEMENT_CV,
                    POLICE_CLEARANCE_CERTIFICATES,
                    PEP_DECLARATION_FORM,
                    ID_AND_PROOF_OF_RESIDENCE
            };
            case "compliance" -> new DocumentType[] {
                    COMPLIANCE_MANUAL,
                    AML_CFT_POLICY,
                    INTERNAL_CONTROLS_MANUAL,
                    RISK_MANAGEMENT_FRAMEWORK,
                    CODE_OF_CONDUCT
            };
            case "operations" -> new DocumentType[] {
                    BUSINESS_PLAN,
                    PREMISES_LEASE_AGREEMENT,
                    IT_INFRASTRUCTURE_DOCUMENT,
                    BUSINESS_CONTINUITY_PLAN
            };
            case "regulatory" -> new DocumentType[] {
                    SECZIM_REGISTRATION_CERTIFICATE,
                    FINANCIAL_SERVICES_LICENSE,
                    TAX_CLEARANCE_CERTIFICATE,
                    ZIMRA_CERTIFICATE
            };
            default -> new DocumentType[] {};
        };
    }

    /**
     * Get document category
     */
    public String getCategory() {
        if (this.name().contains("CERTIFICATE") && !this.name().contains("CLEARANCE")) {
            return "Incorporation";
        } else if (this.name().contains("FINANCIAL") || this.name().contains("ACCOUNTS") ||
                this.name().contains("STATEMENT") || this.name().contains("CAPITAL")) {
            return "Financial";
        } else if (this.name().contains("DIRECTOR") || this.name().contains("CV") ||
                this.name().contains("PERSONNEL") || this.name().contains("PEP") ||
                this.name().contains("POLICE") || this.name().contains("ID")) {
            return "Personnel";
        } else if (this.name().contains("COMPLIANCE") || this.name().contains("POLICY") ||
                this.name().contains("MANUAL") || this.name().contains("AML") ||
                this.name().contains("CFT") || this.name().contains("RISK")) {
            return "Compliance";
        } else if (this.name().contains("REGISTRATION") || this.name().contains("LICENSE") ||
                this.name().contains("CLEARANCE") || this.name().contains("SECZIM") ||
                this.name().contains("ZIMRA")) {
            return "Regulatory";
        } else if (this.name().contains("BUSINESS") || this.name().contains("PLAN") ||
                this.name().contains("PREMISES") || this.name().contains("IT") ||
                this.name().contains("INFRASTRUCTURE")) {
            return "Operations";
        } else if (this.name().contains("INSURANCE")) {
            return "Insurance";
        } else if (this.name().contains("AGREEMENT") || this.name().contains("CLIENT") ||
                this.name().contains("TERMS")) {
            return "Client Agreements";
        } else if (this.name().contains("TRAINING")) {
            return "Training";
        } else if (this.name().contains("SECURITY")) {
            return "Security";
        } else {
            return "Other";
        }
    }

    /**
     * Get file extensions accepted for this document type
     */
    public String[] getAcceptedFileExtensions() {
        return switch (this) {
            case CERTIFICATE_OF_INCORPORATION,
                 MEMORANDUM_AND_ARTICLES_OF_ASSOCIATION,
                 BUSINESS_REGISTRATION_CERTIFICATE,
                 TAX_REGISTRATION_CERTIFICATE,
                 VAT_REGISTRATION_CERTIFICATE,
                 SECZIM_REGISTRATION_CERTIFICATE,
                 FINANCIAL_SERVICES_LICENSE,
                 BROKER_DEALER_LICENSE,
                 INVESTMENT_ADVISOR_LICENSE,
                 PROFESSIONAL_INDEMNITY_INSURANCE,
                 PUBLIC_LIABILITY_INSURANCE,
                 FIDELITY_INSURANCE,
                 FOREIGN_REGISTRATION_CERTIFICATES,
                 FOREIGN_LICENSE_COPIES -> new String[]{"pdf", "jpg", "jpeg", "png"};

            case AUDITED_FINANCIAL_STATEMENTS,
                 MANAGEMENT_ACCOUNTS,
                 BUSINESS_PLAN,
                 COMPLIANCE_MANUAL,
                 AML_CFT_POLICY,
                 CODE_OF_CONDUCT,
                 INTERNAL_CONTROLS_MANUAL,
                 RISK_MANAGEMENT_FRAMEWORK,
                 BUSINESS_CONTINUITY_PLAN,
                 DISASTER_RECOVERY_PLAN,
                 DATA_PROTECTION_POLICY,
                 CLIENT_COMPLAINTS_PROCEDURE,
                 ANTI_MONEY_LAUNDERING_PROGRAM,
                 COUNTER_FINANCING_TERRORISM_PROGRAM,
                 SANCTIONS_COMPLIANCE_PROGRAM,
                 WHISTLEBLOWER_POLICY,
                 CONFLICT_OF_INTEREST_POLICY,
                 CYBER_SECURITY_POLICY,
                 DATA_BACKUP_POLICY,
                 IT_SECURITY_AUDIT_REPORT,
                 SYSTEM_DISASTER_RECOVERY_TEST_REPORT,
                 MARKET_RESEARCH_REPORT,
                 COMPETITOR_ANALYSIS -> new String[]{"pdf", "doc", "docx"};

            case DIRECTORS_CV,
                 KEY_MANAGEMENT_CV,
                 PROFESSIONAL_QUALIFICATIONS,
                 STAFF_TRAINING_RECORDS,
                 COMPLIANCE_TRAINING_MATERIALS,
                 MARKETING_MATERIALS,
                 PREVIOUS_REGULATORY_APPROVALS,
                 PAST_AUDIT_REPORTS,
                 REGULATORY_CORRESPONDENCE,
                 SHAREHOLDER_REGISTER,
                 SHAREHOLDER_AGREEMENTS,
                 RELATED_PARTY_DISCLOSURES,
                 GROUP_STRUCTURE_DIAGRAM,
                 CROSS_BORDER_AGREEMENTS,
                 CLIENT_AGREEMENT_TEMPLATE,
                 TERMS_OF_BUSINESS,
                 CLIENT_RISK_PROFILE_TEMPLATE,
                 SUITABILITY_ASSESSMENT_FORM,
                 CLIENT_ONBOARDING_FORMS -> new String[]{"pdf", "doc", "docx", "xls", "xlsx"};

            case TAX_CLEARANCE_CERTIFICATE,
                 PAYE_CLEARANCE_CERTIFICATE,
                 ZIMRA_CERTIFICATE,
                 BANK_CONFIRMATION_LETTER,
                 PROOF_OF_CAPITAL,
                 ID_AND_PROOF_OF_RESIDENCE,
                 POLICE_CLEARANCE_CERTIFICATES,
                 DECLARATION_OF_NO_CRIMINAL_RECORD,
                 PEP_DECLARATION_FORM,
                 PREMISES_LEASE_AGREEMENT,
                 PREMISES_PHOTOS,
                 IT_INFRASTRUCTURE_DOCUMENT,
                 ORGANIZATIONAL_STRUCTURE,
                 SHARE_CERTIFICATES,
                 AML_CFT_TRAINING_CERTIFICATES -> new String[]{"pdf", "jpg", "jpeg", "png", "doc", "docx"};

            default -> new String[]{"pdf", "doc", "docx", "xls", "xlsx", "jpg", "jpeg", "png"};
        };
    }

    /**
     * Get maximum file size for this document type (in MB)
     */
    public int getMaxFileSizeMB() {
        return switch (this) {
            case AUDITED_FINANCIAL_STATEMENTS,
                 BUSINESS_PLAN,
                 COMPLIANCE_MANUAL -> 20;
            case PREMISES_PHOTOS,
                 ORGANIZATIONAL_STRUCTURE -> 5;
            default -> 10;
        };
    }

    /**
     * Check if file extension is accepted for this document type
     */
    public boolean isFileExtensionAccepted(String extension) {
        String ext = extension.toLowerCase();
        for (String acceptedExt : getAcceptedFileExtensions()) {
            if (acceptedExt.equals(ext)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Get description for this document type
     */
    public String getDescription() {
        return switch (this) {
            case CERTIFICATE_OF_INCORPORATION ->
                    "Official certificate from Companies Registry confirming business incorporation";
            case MEMORANDUM_AND_ARTICLES_OF_ASSOCIATION ->
                    "Constitutional documents outlining company objectives, powers, and governance structure";
            case BUSINESS_REGISTRATION_CERTIFICATE ->
                    "Certificate from Local Authorities confirming business registration";
            case TAX_REGISTRATION_CERTIFICATE ->
                    "Certificate from ZIMRA confirming tax registration";
            case AUDITED_FINANCIAL_STATEMENTS ->
                    "Financial statements audited by registered auditors for the last 3 years";
            case DIRECTORS_CV ->
                    "Detailed curriculum vitae for all directors including qualifications and experience";
            case COMPLIANCE_MANUAL ->
                    "Comprehensive compliance manual detailing policies and procedures";
            case AML_CFT_POLICY ->
                    "Anti-Money Laundering and Counter Financing of Terrorism policy document";
            case BUSINESS_PLAN ->
                    "5-year business plan including market analysis, strategy, and financial projections";
            case SECZIM_REGISTRATION_CERTIFICATE ->
                    "Certificate of registration as a Securities Market Intermediary with SECZim";
            default -> "Document required for SMI registration and compliance";
        };
    }

    @Override
    public String toString() {
        return displayName;
    }
}