package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzgj;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzo implements zzfr<zzgj> {
    private final /* synthetic */ zzee zza;
    private final /* synthetic */ zzb zzb;

    zzo(zzb zzbVar, zzee zzeeVar) {
        this.zzb = zzbVar;
        this.zza = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(zzgj zzgjVar) {
        zzgj zzgjVar2 = zzgjVar;
        this.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzff(zzgjVar2.zzc(), zzgjVar2.zzb(), Long.valueOf(zzgjVar2.zzd()), "Bearer"), null, null, Boolean.valueOf(zzgjVar2.zze()), null, this.zza, this);
    }
}
