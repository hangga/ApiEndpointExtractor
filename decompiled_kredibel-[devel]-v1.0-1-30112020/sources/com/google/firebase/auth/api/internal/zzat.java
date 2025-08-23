package com.google.firebase.auth.api.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzat {
    private final zzel zza;
    private final zzey zzb;

    public zzat(zzel zzelVar, zzey zzeyVar) {
        this.zza = zzelVar;
        this.zzb = zzeyVar;
    }

    final boolean zza() {
        return this.zza.zza().booleanValue() && this.zzb.zza(this.zza.zzd());
    }

    final boolean zzb() {
        return this.zza.zzb().booleanValue() && this.zzb.zzb(this.zza.zzc());
    }
}
