package com.google.android.gms.internal.firebase_auth;

import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
abstract class zzjb {
    private static final zzjb zza;
    private static final zzjb zzb;

    private zzjb() {
    }

    abstract <L> List<L> zza(Object obj, long j);

    abstract <L> void zza(Object obj, Object obj2, long j);

    abstract void zzb(Object obj, long j);

    static zzjb zza() {
        return zza;
    }

    static zzjb zzb() {
        return zzb;
    }

    static {
        zzja zzjaVar = null;
        zza = new zzjd();
        zzb = new zzjc();
    }
}
