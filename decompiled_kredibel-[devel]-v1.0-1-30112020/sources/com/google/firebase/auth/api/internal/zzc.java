package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzgh;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzc implements zzfr<zzgh> {
    private final /* synthetic */ zzee zza;
    private final /* synthetic */ zzb zzb;

    zzc(zzb zzbVar, zzee zzeeVar) {
        this.zzb = zzbVar;
        this.zza = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(zzgh zzghVar) {
        zzgh zzghVar2 = zzghVar;
        if (!zzghVar2.zzg()) {
            this.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzff(zzghVar2.zzc(), zzghVar2.zzb(), Long.valueOf(zzghVar2.zzd()), "Bearer"), null, null, false, null, this.zza, this);
        } else if (this.zzb.zzc.zzb()) {
            this.zza.zza(new com.google.android.gms.internal.firebase_auth.zzem(zzghVar2.zzf(), zzghVar2.zze(), null));
        } else {
            zzb.zza.e("Need to do multi-factor auth, but SDK does not support it.", new Object[0]);
            zza("REQUIRES_SECOND_FACTOR_AUTH");
        }
    }
}
