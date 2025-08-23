package com.wickerlabs.logmanager;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import com.wickerlabs.logmanager.interfaces.CallLogObject;
import java.text.DecimalFormat;

/* loaded from: classes2.dex */
public class LogObject implements CallLogObject {
    private Context context;
    private long date;
    private int duration;
    private String number;
    private int type;

    public LogObject() {
    }

    public LogObject(Context context) {
        this.context = context;
    }

    @Override // com.wickerlabs.logmanager.interfaces.CallLogObject
    public String getNumber() {
        return this.number;
    }

    @Override // com.wickerlabs.logmanager.interfaces.CallLogObject
    public void setNumber(String str) {
        this.number = str;
    }

    @Override // com.wickerlabs.logmanager.interfaces.CallLogObject
    public int getType() {
        return this.type;
    }

    @Override // com.wickerlabs.logmanager.interfaces.CallLogObject
    public void setType(int i) {
        this.type = i;
    }

    @Override // com.wickerlabs.logmanager.interfaces.CallLogObject
    public long getDate() {
        return this.date;
    }

    @Override // com.wickerlabs.logmanager.interfaces.CallLogObject
    public void setDate(long j) {
        this.date = j;
    }

    @Override // com.wickerlabs.logmanager.interfaces.CallLogObject
    public int getDuration() {
        return this.duration;
    }

    @Override // com.wickerlabs.logmanager.interfaces.CallLogObject
    public void setDuration(int i) {
        this.duration = i;
    }

    @Override // com.wickerlabs.logmanager.interfaces.CallLogObject
    public String getCoolDuration() {
        return getCoolDuration(getDuration());
    }

    @Override // com.wickerlabs.logmanager.interfaces.CallLogObject
    public String getContactName() {
        if (getNumber() != null) {
            return findNameByNumber(getNumber());
        }
        return null;
    }

    private String findNameByNumber(String str) {
        Cursor cursorQuery = this.context.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{"display_name"}, null, new String[]{"display_name"}, null);
        if (cursorQuery == null) {
            return null;
        }
        String string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("display_name")) : null;
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return string == null ? str : string;
    }

    private String getCoolDuration(float f) throws NumberFormatException {
        if (f >= 0.0f && f < 3600.0f) {
            String strValueOf = String.valueOf(f / 60.0f);
            String strSubstring = strValueOf.substring(0, strValueOf.lastIndexOf("."));
            String str = "0" + strValueOf.substring(strValueOf.lastIndexOf("."));
            int i = Integer.parseInt(strSubstring);
            float f2 = Float.parseFloat(str) * 60.0f;
            return i + " min " + new DecimalFormat("#").format(f2) + " secs";
        }
        if (f < 3600.0f) {
            return "";
        }
        String strValueOf2 = String.valueOf(f / 3600.0f);
        String strSubstring2 = strValueOf2.substring(0, strValueOf2.lastIndexOf("."));
        String str2 = "0" + strValueOf2.substring(strValueOf2.lastIndexOf("."));
        int i2 = Integer.parseInt(strSubstring2);
        float f3 = Float.parseFloat(str2) * 60.0f;
        return i2 + " hrs " + new DecimalFormat("#").format(f3) + " min";
    }
}
