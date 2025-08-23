package com.google.firebase.auth.api.internal;

import com.google.firebase.auth.EmailAuthCredential;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzf implements zzfr<com.google.android.gms.internal.firebase_auth.zzff> {
    private final /* synthetic */ EmailAuthCredential zza;
    private final /* synthetic */ zzee zzb;
    private final /* synthetic */ zzb zzc;

    zzf(zzb zzbVar, EmailAuthCredential emailAuthCredential, zzee zzeeVar) {
        this.zzc = zzbVar;
        this.zza = emailAuthCredential;
        this.zzb = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zzb.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        this.zzc.zza(new com.google.android.gms.internal.firebase_auth.zzer(this.zza, zzffVar.zzd()), this.zzb);
    }
}
