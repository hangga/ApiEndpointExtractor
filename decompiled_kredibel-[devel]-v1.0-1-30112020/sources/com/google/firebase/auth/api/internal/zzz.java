package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzge;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzz implements zzfr<zzge> {
    private final /* synthetic */ zzee zza;
    private final /* synthetic */ zzb zzb;

    zzz(zzb zzbVar, zzee zzeeVar) {
        this.zzb = zzbVar;
        this.zza = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(zzge zzgeVar) {
        zzge zzgeVar2 = zzgeVar;
        if (!zzgeVar2.zzo()) {
            this.zzb.zza(zzgeVar2, this.zza, this);
        } else if (this.zzb.zzc.zzb()) {
            this.zza.zza(new com.google.android.gms.internal.firebase_auth.zzem(zzgeVar2.zzn(), zzgeVar2.zzm(), zzgeVar2.zzp()));
        } else {
            zzb.zza.e("Need to do multi-factor auth, but SDK does not support it.", new Object[0]);
            zza("REQUIRES_SECOND_FACTOR_AUTH");
        }
    }
}
