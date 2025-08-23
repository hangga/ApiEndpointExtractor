package com.github.tamir7.contacts;

/* loaded from: classes.dex */
public class PhoneNumber {
    private final String label;
    private final String normalizedNumber;
    private final String number;
    private final Type type;

    public enum Type {
        CUSTOM,
        HOME,
        MOBILE,
        WORK,
        FAX_WORK,
        FAX_HOME,
        PAGER,
        OTHER,
        CALLBACK,
        CAR,
        COMPANY_MAIN,
        ISDN,
        MAIN,
        OTHER_FAX,
        RADIO,
        TELEX,
        TTY_TDD,
        WORK_MOBILE,
        WORK_PAGER,
        ASSISTANT,
        MMS,
        UNKNOWN;

        static Type fromValue(int i) {
            switch (i) {
                case 0:
                    return CUSTOM;
                case 1:
                    return HOME;
                case 2:
                    return MOBILE;
                case 3:
                    return WORK;
                case 4:
                    return FAX_WORK;
                case 5:
                    return FAX_HOME;
                case 6:
                    return PAGER;
                case 7:
                    return OTHER;
                case 8:
                    return CALLBACK;
                case 9:
                    return CAR;
                case 10:
                    return COMPANY_MAIN;
                case 11:
                    return ISDN;
                case 12:
                    return MAIN;
                case 13:
                    return OTHER_FAX;
                case 14:
                    return RADIO;
                case 15:
                    return TELEX;
                case 16:
                    return TTY_TDD;
                case 17:
                    return WORK_MOBILE;
                case 18:
                    return WORK_PAGER;
                case 19:
                    return ASSISTANT;
                case 20:
                    return MMS;
                default:
                    return UNKNOWN;
            }
        }
    }

    PhoneNumber(String str, Type type, String str2) {
        this.number = str;
        this.type = type;
        this.label = null;
        this.normalizedNumber = str2;
    }

    PhoneNumber(String str, String str2, String str3) {
        this.number = str;
        this.type = Type.CUSTOM;
        this.label = str2;
        this.normalizedNumber = str3;
    }

    public String getNumber() {
        return this.number;
    }

    public String getLabel() {
        return this.label;
    }

    public String getNormalizedNumber() {
        return this.normalizedNumber;
    }

    public Type getType() {
        return this.type;
    }

    public boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PhoneNumber phoneNumber = (PhoneNumber) obj;
        if (this.number.equals(phoneNumber.number) && this.type == phoneNumber.type && ((str = this.label) == null ? phoneNumber.label == null : str.equals(phoneNumber.label))) {
            String str2 = this.normalizedNumber;
            if (str2 != null) {
                if (str2.equals(phoneNumber.normalizedNumber)) {
                    return true;
                }
            } else if (phoneNumber.normalizedNumber == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.number.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.normalizedNumber;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
