package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzfw;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzr implements zzfr<com.google.android.gms.internal.firebase_auth.zzff> {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzee zzc;
    private final /* synthetic */ zzb zzd;

    zzr(zzb zzbVar, String str, String str2, zzee zzeeVar) {
        this.zzd = zzbVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zzc.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        com.google.android.gms.internal.firebase_auth.zzff zzffVar2 = zzffVar;
        zzfw zzfwVar = new zzfw();
        zzfwVar.zzb(zzffVar2.zzd()).zzc(this.zza).zzd(this.zzb);
        this.zzd.zza(this.zzc, zzffVar2, zzfwVar, this);
    }
}
