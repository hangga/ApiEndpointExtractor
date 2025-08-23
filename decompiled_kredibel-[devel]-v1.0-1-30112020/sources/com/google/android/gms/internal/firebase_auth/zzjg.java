package com.google.android.gms.internal.firebase_auth;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzjg implements zzjo {
    private zzjo[] zza;

    zzjg(zzjo... zzjoVarArr) {
        this.zza = zzjoVarArr;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjo
    public final boolean zza(Class<?> cls) {
        for (zzjo zzjoVar : this.zza) {
            if (zzjoVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjo
    public final zzjp zzb(Class<?> cls) {
        for (zzjo zzjoVar : this.zza) {
            if (zzjoVar.zza(cls)) {
                return zzjoVar.zzb(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }
}
