package com.google.firebase.auth.api.internal;

import android.content.Context;
import com.google.android.gms.internal.firebase_auth.zzgk;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzq implements zzfr<com.google.android.gms.internal.firebase_auth.zzff> {
    final /* synthetic */ zzee zza;
    final /* synthetic */ zzb zzb;
    private final /* synthetic */ zzgk zzc;
    private final /* synthetic */ Context zzd = null;

    zzq(zzb zzbVar, zzgk zzgkVar, Context context, zzee zzeeVar) {
        this.zzb = zzbVar;
        this.zzc = zzgkVar;
        this.zza = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        this.zzc.zza(zzffVar.zzd());
        this.zzb.zzb.zza(this.zzd, this.zzc, new zzt(this, this));
    }
}
