package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzfw;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzu implements zzfr<com.google.android.gms.internal.firebase_auth.zzff> {
    private final /* synthetic */ zzee zza;
    private final /* synthetic */ zzb zzb;

    zzu(zzb zzbVar, zzee zzeeVar) {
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
        zzfw zzfwVar = new zzfw();
        zzfwVar.zzb(zzffVar2.zzd()).zzc(null).zzd(null);
        this.zzb.zza(this.zza, zzffVar2, zzfwVar, this);
    }
}
