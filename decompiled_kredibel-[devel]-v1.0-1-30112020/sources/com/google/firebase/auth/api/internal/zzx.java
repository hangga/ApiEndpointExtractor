package com.google.firebase.auth.api.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzx implements zzfr<com.google.android.gms.internal.firebase_auth.zzff> {
    final /* synthetic */ String zza;
    final /* synthetic */ zzee zzb;
    final /* synthetic */ zzb zzc;

    zzx(zzb zzbVar, String str, zzee zzeeVar) {
        this.zzc = zzbVar;
        this.zza = str;
        this.zzb = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zzb.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        com.google.android.gms.internal.firebase_auth.zzff zzffVar2 = zzffVar;
        this.zzc.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzev(zzffVar2.zzd()), new zzw(this, this, zzffVar2));
    }
}
