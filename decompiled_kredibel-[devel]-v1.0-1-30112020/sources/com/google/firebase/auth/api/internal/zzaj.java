package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzfw;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzaj implements zzfr<com.google.android.gms.internal.firebase_auth.zzff> {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzee zzb;
    private final /* synthetic */ zzb zzc;

    zzaj(zzb zzbVar, String str, zzee zzeeVar) {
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
        String strZzd = zzffVar2.zzd();
        zzfw zzfwVar = new zzfw();
        zzfwVar.zzb(strZzd).zzd(this.zza);
        this.zzc.zza(this.zzb, zzffVar2, zzfwVar, this);
    }
}
