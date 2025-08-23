package com.github.tamir7.contacts;

import android.database.Cursor;
import android.os.Build;
import com.github.tamir7.contacts.Address;
import com.github.tamir7.contacts.Email;
import com.github.tamir7.contacts.Event;
import com.github.tamir7.contacts.PhoneNumber;

/* loaded from: classes.dex */
class CursorHelper {
    private final Cursor c;

    CursorHelper(Cursor cursor) {
        this.c = cursor;
    }

    Long getContactId() {
        return getLong(this.c, "contact_id");
    }

    String getMimeType() {
        return getString(this.c, "mimetype");
    }

    String getDisplayName() {
        return getString(this.c, "display_name");
    }

    String getGivenName() {
        return getString(this.c, "data2");
    }

    String getFamilyName() {
        return getString(this.c, "data3");
    }

    String getCompanyName() {
        return getString(this.c, "data1");
    }

    String getCompanyTitle() {
        return getString(this.c, "data4");
    }

    String getWebsite() {
        return getString(this.c, "data1");
    }

    String getNote() {
        return getString(this.c, "data1");
    }

    Address getAddress() {
        String string = getString(this.c, "data1");
        if (string == null) {
            return null;
        }
        Integer num = getInt(this.c, "data2");
        Address.Type typeFromValue = num == null ? Address.Type.UNKNOWN : Address.Type.fromValue(num.intValue());
        String string2 = getString(this.c, "data4");
        String string3 = getString(this.c, "data7");
        String string4 = getString(this.c, "data8");
        String string5 = getString(this.c, "data9");
        String string6 = getString(this.c, "data10");
        if (!typeFromValue.equals(Address.Type.CUSTOM)) {
            return new Address(string, string2, string3, string4, string5, string6, typeFromValue);
        }
        return new Address(string, string2, string3, string4, string5, string6, getString(this.c, "data3"));
    }

    PhoneNumber getPhoneNumber() {
        PhoneNumber.Type typeFromValue;
        String string = getString(this.c, "data1");
        if (string == null) {
            return null;
        }
        String string2 = Build.VERSION.SDK_INT >= 16 ? getString(this.c, "data4") : null;
        Integer num = getInt(this.c, "data2");
        if (num == null) {
            typeFromValue = PhoneNumber.Type.UNKNOWN;
        } else {
            typeFromValue = PhoneNumber.Type.fromValue(num.intValue());
        }
        if (!typeFromValue.equals(PhoneNumber.Type.CUSTOM)) {
            return new PhoneNumber(string, typeFromValue, string2);
        }
        return new PhoneNumber(string, getString(this.c, "data3"), string2);
    }

    Email getEmail() {
        String string = getString(this.c, "data1");
        if (string == null) {
            return null;
        }
        Integer num = getInt(this.c, "data2");
        Email.Type typeFromValue = num == null ? Email.Type.UNKNOWN : Email.Type.fromValue(num.intValue());
        if (!typeFromValue.equals(Email.Type.CUSTOM)) {
            return new Email(string, typeFromValue);
        }
        return new Email(string, getString(this.c, "data3"));
    }

    String getPhotoUri() {
        return getString(this.c, "photo_uri");
    }

    Event getEvent() {
        String string = getString(this.c, "data1");
        if (string == null) {
            return null;
        }
        Integer num = getInt(this.c, "data2");
        Event.Type typeFromValue = num == null ? Event.Type.UNKNOWN : Event.Type.fromValue(num.intValue());
        if (!typeFromValue.equals(Event.Type.CUSTOM)) {
            return new Event(string, typeFromValue);
        }
        return new Event(string, getString(this.c, "data3"));
    }

    private String getString(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1) {
            return null;
        }
        return cursor.getString(columnIndex);
    }

    private Integer getInt(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1) {
            return null;
        }
        return Integer.valueOf(cursor.getInt(columnIndex));
    }

    private Long getLong(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1) {
            return null;
        }
        return Long.valueOf(cursor.getLong(columnIndex));
    }
}
