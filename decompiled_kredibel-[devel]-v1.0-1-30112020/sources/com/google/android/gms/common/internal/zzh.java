package com.google.android.gms.common.internal;

/* compiled from: com.google.android.gms:play-services-basement@@17.1.1 */
/* loaded from: classes.dex */
public final class zzh {
    private final String packageName;
    private final int zzek = 129;
    private final boolean zzel;
    private final String zzet;
    private final boolean zzeu;

    public zzh(String str, String str2, boolean z, int i, boolean z2) {
        this.packageName = str;
        this.zzet = str2;
        this.zzeu = z;
        this.zzel = z2;
    }

    final String zzt() {
        return this.zzet;
    }

    final String getPackageName() {
        return this.packageName;
    }

    final int zzq() {
        return this.zzek;
    }

    final boolean getUseDynamicLookup() {
        return this.zzel;
    }
}
