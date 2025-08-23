package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzft implements com.google.firebase.auth.api.internal.zzen<zzft, zzp.zzm> {
    private String zza;

    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.firebase.auth.api.internal.zzen
    public final zzkb<zzp.zzm> zza() {
        return zzp.zzm.zzb();
    }

    @Override // com.google.firebase.auth.api.internal.zzen
    public final /* synthetic */ com.google.firebase.auth.api.internal.zzen zza(zzjr zzjrVar) {
        if (!(zzjrVar instanceof zzp.zzm)) {
            throw new IllegalArgumentException("The passed proto must be an instance of SendVerificationCodeResponse.");
        }
        this.zza = ((zzp.zzm) zzjrVar).zza();
        return this;
    }
}
