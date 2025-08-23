package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
abstract class zziq {
    private static final zziq zza;
    private static final zziq zzb;

    private zziq() {
    }

    abstract <L> List<L> zza(Object obj, long j);

    abstract <L> void zza(Object obj, Object obj2, long j);

    abstract void zzb(Object obj, long j);

    static zziq zza() {
        return zza;
    }

    static zziq zzb() {
        return zzb;
    }

    static {
        zzip zzipVar = null;
        zza = new zzis();
        zzb = new zzir();
    }
}
