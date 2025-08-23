package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzfx;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzae implements zzfr<zzfx> {
    private final /* synthetic */ zzee zza;
    private final /* synthetic */ zzb zzb;

    zzae(zzb zzbVar, zzee zzeeVar) {
        this.zzb = zzbVar;
        this.zza = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(zzfx zzfxVar) {
        zzfx zzfxVar2 = zzfxVar;
        this.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzff(zzfxVar2.zzc(), zzfxVar2.zzb(), Long.valueOf(zzfxVar2.zzd()), "Bearer"), null, null, true, null, this.zza, this);
    }
}
