package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzgg;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzn implements zzfr<zzgg> {
    private final /* synthetic */ zzee zza;
    private final /* synthetic */ zzb zzb;

    zzn(zzb zzbVar, zzee zzeeVar) {
        this.zzb = zzbVar;
        this.zza = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(zzgg zzggVar) {
        zzgg zzggVar2 = zzggVar;
        this.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzff(zzggVar2.zzc(), zzggVar2.zzb(), Long.valueOf(zzggVar2.zzd()), "Bearer"), null, null, Boolean.valueOf(zzggVar2.zze()), null, this.zza, this);
    }
}
