package com.github.tamir7.contacts;

import android.content.Context;

/* loaded from: classes.dex */
public final class Contacts {
    private static Context context;

    private Contacts() {
    }

    public static void initialize(Context context2) {
        context = context2.getApplicationContext();
    }

    public static Query getQuery() {
        Context context2 = context;
        if (context2 == null) {
            throw new IllegalStateException("Contacts library not initialized");
        }
        return new Query(context2);
    }
}
