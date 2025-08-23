package com.google.android.gms.internal.firebase_auth;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzkd {
    private static final zzkd zza = new zzkd();
    private final ConcurrentMap<Class<?>, zzkh<?>> zzc = new ConcurrentHashMap();
    private final zzkg zzb = new zzje();

    public static zzkd zza() {
        return zza;
    }

    public final <T> zzkh<T> zza(Class<T> cls) {
        zzii.zza(cls, "messageType");
        zzkh<T> zzkhVar = (zzkh) this.zzc.get(cls);
        if (zzkhVar != null) {
            return zzkhVar;
        }
        zzkh<T> zzkhVarZza = this.zzb.zza(cls);
        zzii.zza(cls, "messageType");
        zzii.zza(zzkhVarZza, "schema");
        zzkh<T> zzkhVar2 = (zzkh) this.zzc.putIfAbsent(cls, zzkhVarZza);
        return zzkhVar2 != null ? zzkhVar2 : zzkhVarZza;
    }

    public final <T> zzkh<T> zza(T t) {
        return zza((Class) t.getClass());
    }

    private zzkd() {
    }
}
