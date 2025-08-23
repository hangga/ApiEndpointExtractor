package com.github.tamir7.contacts;

/* loaded from: classes.dex */
public class Address {
    private final String city;
    private final String country;
    private final String formattedAddress;
    private final String label;
    private final String postcode;
    private final String region;
    private final String street;
    private final Type type;

    public enum Type {
        CUSTOM,
        HOME,
        WORK,
        OTHER,
        UNKNOWN;

        static Type fromValue(int i) {
            if (i == 0) {
                return CUSTOM;
            }
            if (i == 1) {
                return HOME;
            }
            if (i == 2) {
                return WORK;
            }
            if (i == 3) {
                return OTHER;
            }
            return UNKNOWN;
        }
    }

    private Address(String str, String str2, String str3, String str4, String str5, String str6, Type type, String str7) {
        this.formattedAddress = str;
        this.street = str2;
        this.city = str3;
        this.region = str4;
        this.postcode = str5;
        this.country = str6;
        this.type = type;
        this.label = str7;
    }

    Address(String str, String str2, String str3, String str4, String str5, String str6, Type type) {
        this(str, str2, str3, str4, str5, str6, type, null);
    }

    Address(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(str, str2, str3, str4, str5, str6, Type.CUSTOM, str7);
    }

    public String getFormattedAddress() {
        return this.formattedAddress;
    }

    public Type getType() {
        return this.type;
    }

    public String getStreet() {
        return this.street;
    }

    public String getCity() {
        return this.city;
    }

    public String getRegion() {
        return this.region;
    }

    public String getPostcode() {
        return this.postcode;
    }

    public String getCountry() {
        return this.country;
    }

    public String getLabel() {
        return this.label;
    }
}
