package com.github.tamir7.contacts;

/* loaded from: classes.dex */
public class Event {
    private final String label;
    private final String startDate;
    private final Type type;

    public enum Type {
        CUSTOM,
        ANNIVERSARY,
        OTHER,
        BIRTHDAY,
        UNKNOWN;

        static Type fromValue(int i) {
            if (i == 0) {
                return CUSTOM;
            }
            if (i == 1) {
                return ANNIVERSARY;
            }
            if (i == 2) {
                return OTHER;
            }
            if (i == 3) {
                return BIRTHDAY;
            }
            return UNKNOWN;
        }
    }

    Event(String str, Type type) {
        this.startDate = str;
        this.type = type;
        this.label = null;
    }

    Event(String str, String str2) {
        this.startDate = str;
        this.type = Type.CUSTOM;
        this.label = str2;
    }

    public String getStartDate() {
        return this.startDate;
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
        Event event = (Event) obj;
        if (this.startDate.equals(event.startDate) && this.type == event.type) {
            String str = this.label;
            if (str != null) {
                if (str.equals(event.label)) {
                    return true;
                }
            } else if (event.label == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.startDate.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.label;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
