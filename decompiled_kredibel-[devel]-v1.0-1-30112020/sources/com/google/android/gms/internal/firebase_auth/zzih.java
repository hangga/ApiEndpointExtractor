package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzig;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzih implements zzjo {
    private static final zzih zza = new zzih();

    private zzih() {
    }

    public static zzih zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjo
    public final boolean zza(Class<?> cls) {
        return zzig.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjo
    public final zzjp zzb(Class<?> cls) {
        if (!zzig.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (zzjp) zzig.zza(cls.asSubclass(zzig.class)).zza(zzig.zze.zzc, (Object) null, (Object) null);
        } catch (Exception e) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e);
        }
    }
}
