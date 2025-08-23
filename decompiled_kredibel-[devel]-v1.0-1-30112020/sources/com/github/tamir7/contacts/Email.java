package com.github.tamir7.contacts;

/* loaded from: classes.dex */
public class Email {
    private final String address;
    private final String label;
    private final Type type;

    public enum Type {
        CUSTOM,
        HOME,
        WORK,
        OTHER,
        MOBILE,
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
            if (i == 4) {
                return MOBILE;
            }
            return UNKNOWN;
        }
    }

    Email(String str, Type type) {
        this.address = str;
        this.type = type;
        this.label = null;
    }

    Email(String str, String str2) {
        this.address = str;
        this.type = Type.CUSTOM;
        this.label = str2;
    }

    public String getAddress() {
        return this.address;
    }

    public Type getType() {
        return this.type;
    }

    public String getLabel() {
        return this.label;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Email email = (Email) obj;
        if (this.address.equals(email.address) && this.type == email.type) {
            String str = this.label;
            if (str != null) {
                if (str.equals(email.label)) {
                    return true;
                }
            } else if (email.label == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.address.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.label;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
