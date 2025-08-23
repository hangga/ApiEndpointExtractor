package com.google.firebase.auth.api.internal;

import android.content.Context;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzs implements zzfr<com.google.android.gms.internal.firebase_auth.zzff> {
    final /* synthetic */ zzee zza;
    final /* synthetic */ zzb zzb;
    private final /* synthetic */ com.google.android.gms.internal.firebase_auth.zzgc zzc;

    zzs(zzb zzbVar, com.google.android.gms.internal.firebase_auth.zzgc zzgcVar, zzee zzeeVar) {
        this.zzb = zzbVar;
        this.zzc = zzgcVar;
        this.zza = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        com.google.android.gms.internal.firebase_auth.zzff zzffVar2 = zzffVar;
        if (this.zzb.zzc.zza()) {
            this.zzc.zzc(true);
        }
        this.zzc.zza(zzffVar2.zzd());
        this.zzb.zzb.zza((Context) null, this.zzc, new zzv(this, this));
    }
}
