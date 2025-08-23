package com.wickerlabs.logmanager;

import android.content.Context;
import android.database.Cursor;
import android.provider.CallLog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LogsManager {
    public static final int ALL_CALLS = 814;
    public static final int INCOMING = 1;
    public static final int INCOMING_CALLS = 672;
    public static final int MISSED = 3;
    public static final int MISSED_CALLS = 874;
    public static final int OUTGOING = 2;
    public static final int OUTGOING_CALLS = 609;
    private static final int READ_CALL_LOG = 47;
    public static final int TOTAL = 579;
    private Context context;

    public LogsManager(Context context) {
        this.context = context;
    }

    public int getOutgoingDuration() {
        Cursor cursorQuery = this.context.getContentResolver().query(CallLog.Calls.CONTENT_URI, null, "type = 2", null, null);
        int columnIndex = cursorQuery.getColumnIndex("duration");
        int i = 0;
        while (cursorQuery.moveToNext()) {
            i += Integer.parseInt(cursorQuery.getString(columnIndex));
        }
        cursorQuery.close();
        return i;
    }

    public int getIncomingDuration() {
        Cursor cursorQuery = this.context.getContentResolver().query(CallLog.Calls.CONTENT_URI, null, "type = 1", null, null);
        int columnIndex = cursorQuery.getColumnIndex("duration");
        int i = 0;
        while (cursorQuery.moveToNext()) {
            i += Integer.parseInt(cursorQuery.getString(columnIndex));
        }
        cursorQuery.close();
        return i;
    }

    public int getTotalDuration() {
        Cursor cursorQuery = this.context.getContentResolver().query(CallLog.Calls.CONTENT_URI, null, null, null, null);
        int columnIndex = cursorQuery.getColumnIndex("duration");
        int i = 0;
        while (cursorQuery.moveToNext()) {
            i += Integer.parseInt(cursorQuery.getString(columnIndex));
        }
        cursorQuery.close();
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d7 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getCoolDuration(int r8) throws java.lang.NumberFormatException {
        /*
            r7 = this;
            r0 = 1
            r1 = 0
            if (r8 == r0) goto L17
            r0 = 2
            if (r8 == r0) goto L12
            r0 = 579(0x243, float:8.11E-43)
            if (r8 == r0) goto Ld
            r8 = 0
            goto L1c
        Ld:
            int r8 = r7.getTotalDuration()
            goto L1b
        L12:
            int r8 = r7.getOutgoingDuration()
            goto L1b
        L17:
            int r8 = r7.getIncomingDuration()
        L1b:
            float r8 = (float) r8
        L1c:
            java.lang.String r0 = "#"
            java.lang.String r2 = "0"
            r3 = 0
            r4 = 1114636288(0x42700000, float:60.0)
            r5 = 1163984896(0x45610000, float:3600.0)
            java.lang.String r6 = "."
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 < 0) goto L81
            int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r1 >= 0) goto L81
            float r8 = r8 / r4
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r1 = r8.lastIndexOf(r6)
            java.lang.String r1 = r8.substring(r3, r1)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            int r2 = r8.lastIndexOf(r6)
            java.lang.String r8 = r8.substring(r2)
            r3.append(r8)
            java.lang.String r8 = r3.toString()
            int r1 = java.lang.Integer.parseInt(r1)
            float r8 = java.lang.Float.parseFloat(r8)
            float r8 = r8 * r4
            java.text.DecimalFormat r2 = new java.text.DecimalFormat
            r2.<init>(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " min "
            r0.append(r1)
            double r3 = (double) r8
            java.lang.String r8 = r2.format(r3)
            r0.append(r8)
            java.lang.String r8 = " secs"
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            goto Ld9
        L81:
            int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r1 < 0) goto Ld7
            float r8 = r8 / r5
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r1 = r8.lastIndexOf(r6)
            java.lang.String r1 = r8.substring(r3, r1)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            int r2 = r8.lastIndexOf(r6)
            java.lang.String r8 = r8.substring(r2)
            r3.append(r8)
            java.lang.String r8 = r3.toString()
            int r1 = java.lang.Integer.parseInt(r1)
            float r8 = java.lang.Float.parseFloat(r8)
            float r8 = r8 * r4
            java.text.DecimalFormat r2 = new java.text.DecimalFormat
            r2.<init>(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " hrs "
            r0.append(r1)
            double r3 = (double) r8
            java.lang.String r8 = r2.format(r3)
            r0.append(r8)
            java.lang.String r8 = " min"
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            goto Ld9
        Ld7:
            java.lang.String r8 = ""
        Ld9:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wickerlabs.logmanager.LogsManager.getCoolDuration(int):java.lang.String");
    }

    public List<LogObject> getLogs(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = this.context.getContentResolver().query(CallLog.Calls.CONTENT_URI, null, i != 609 ? i != 672 ? (i == 814 || i != 874) ? null : "type = 3" : "type = 1" : "type = 2", null, null);
        int columnIndex = cursorQuery.getColumnIndex("number");
        int columnIndex2 = cursorQuery.getColumnIndex("type");
        int columnIndex3 = cursorQuery.getColumnIndex("date");
        int columnIndex4 = cursorQuery.getColumnIndex("duration");
        while (cursorQuery.moveToNext()) {
            LogObject logObject = new LogObject(this.context);
            logObject.setNumber(cursorQuery.getString(columnIndex));
            logObject.setType(cursorQuery.getInt(columnIndex2));
            logObject.setDuration(cursorQuery.getInt(columnIndex4));
            logObject.setDate(cursorQuery.getLong(columnIndex3));
            arrayList.add(logObject);
        }
        cursorQuery.close();
        return arrayList;
    }
}
