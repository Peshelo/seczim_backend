package tech.stabnashiamunashe.risk.utils.constants;

import java.util.*;

/**
 * Common currency codes and utilities
 * Based on ISO 4217 standard
 */
public final class CurrencyConstants {

    private CurrencyConstants() {
        // Utility class
    }

    // Major Currencies
    public static final String USD = "USD"; // US Dollar
    public static final String EUR = "EUR"; // Euro
    public static final String GBP = "GBP"; // British Pound
    public static final String JPY = "JPY"; // Japanese Yen
    public static final String CHF = "CHF"; // Swiss Franc

    // African Currencies
    public static final String BWP = "BWP"; // Botswana Pula
    public static final String ZAR = "ZAR"; // South African Rand
    public static final String NAD = "NAD"; // Namibian Dollar
    public static final String ZWL = "ZWL"; // Zimbabwean Dollar
    public static final String KES = "KES"; // Kenyan Shilling
    public static final String NGN = "NGN"; // Nigerian Naira
    public static final String GHS = "GHS"; // Ghanaian Cedi
    public static final String TZS = "TZS"; // Tanzanian Shilling
    public static final String UGX = "UGX"; // Ugandan Shilling
    public static final String MUR = "MUR"; // Mauritian Rupee
    public static final String EGP = "EGP"; // Egyptian Pound
    public static final String MAD = "MAD"; // Moroccan Dirham

    // Other Major Currencies
    public static final String AUD = "AUD"; // Australian Dollar
    public static final String CAD = "CAD"; // Canadian Dollar
    public static final String CNY = "CNY"; // Chinese Yuan
    public static final String INR = "INR"; // Indian Rupee
    public static final String BRL = "BRL"; // Brazilian Real

    /**
     * Map of currency codes to full names
     */
    public static final Map<String, String> CURRENCY_NAMES = Collections.unmodifiableMap(
            new HashMap<String, String>() {{
                put(USD, "US Dollar");
                put(EUR, "Euro");
                put(GBP, "British Pound Sterling");
                put(JPY, "Japanese Yen");
                put(CHF, "Swiss Franc");
                put(BWP, "Botswana Pula");
                put(ZAR, "South African Rand");
                put(NAD, "Namibian Dollar");
                put(ZWL, "Zimbabwean Dollar");
                put(KES, "Kenyan Shilling");
                put(NGN, "Nigerian Naira");
                put(GHS, "Ghanaian Cedi");
                put(TZS, "Tanzanian Shilling");
                put(UGX, "Ugandan Shilling");
                put(MUR, "Mauritian Rupee");
                put(EGP, "Egyptian Pound");
                put(MAD, "Moroccan Dirham");
                put(AUD, "Australian Dollar");
                put(CAD, "Canadian Dollar");
                put(CNY, "Chinese Yuan");
                put(INR, "Indian Rupee");
                put(BRL, "Brazilian Real");
            }}
    );

    /**
     * Get currency display name
     */
    public static String getCurrencyName(String code) {
        return CURRENCY_NAMES.getOrDefault(code, code);
    }

    /**
     * Get all supported currency codes
     */
    public static Set<String> getSupportedCurrencies() {
        return CURRENCY_NAMES.keySet();
    }

    /**
     * Validate currency code
     */
    public static boolean isValidCurrency(String code) {
        if (code == null || code.length() != 3) {
            return false;
        }
        // Basic validation - you can enhance this
        return code.matches("[A-Z]{3}");
    }

    /**
     * Check if currency is supported
     */
    public static boolean isSupportedCurrency(String code) {
        return CURRENCY_NAMES.containsKey(code);
    }

    /**
     * Currency groups for regional reporting
     */
    public static final class CurrencyGroups {
        public static final Set<String> AFRICAN_CURRENCIES = Set.of(
                BWP, ZAR, NAD, ZWL, KES, NGN, GHS, TZS, UGX, MUR, EGP, MAD
        );

        public static final Set<String> MAJOR_CURRENCIES = Set.of(
                USD, EUR, GBP, JPY, CHF
        );

        public static final Set<String> EMERGING_MARKETS = Set.of(
                CNY, INR, BRL, ZAR, MUR
        );
    }
}