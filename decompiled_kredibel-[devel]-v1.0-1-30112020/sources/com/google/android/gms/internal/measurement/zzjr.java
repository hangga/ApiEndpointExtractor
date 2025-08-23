package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
final class zzjr {
    private static final zzjr zza = new zzjr();
    private final ConcurrentMap<Class<?>, zzjv<?>> zzc = new ConcurrentHashMap();
    private final zzjy zzb = new zzit();

    public static zzjr zza() {
        return zza;
    }

    public final <T> zzjv<T> zza(Class<T> cls) {
        zzhx.zza(cls, "messageType");
        zzjv<T> zzjvVar = (zzjv) this.zzc.get(cls);
        if (zzjvVar != null) {
            return zzjvVar;
        }
        zzjv<T> zzjvVarZza = this.zzb.zza(cls);
        zzhx.zza(cls, "messageType");
        zzhx.zza(zzjvVarZza, "schema");
        zzjv<T> zzjvVar2 = (zzjv) this.zzc.putIfAbsent(cls, zzjvVarZza);
        return zzjvVar2 != null ? zzjvVar2 : zzjvVarZza;
    }

    public final <T> zzjv<T> zza(T t) {
        return zza((Class) t.getClass());
    }

    private zzjr() {
    }
}
