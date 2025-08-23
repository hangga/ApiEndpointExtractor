package com.google.firebase.auth.api.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzy implements zzfr<com.google.android.gms.internal.firebase_auth.zzff> {
    final /* synthetic */ zzee zza;
    private final /* synthetic */ zzb zzb;

    zzy(zzb zzbVar, zzee zzeeVar) {
        this.zzb = zzbVar;
        this.zza = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        com.google.android.gms.internal.firebase_auth.zzff zzffVar2 = zzffVar;
        this.zzb.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzev(zzffVar2.zzd()), new zzab(this, this, zzffVar2));
    }
}
