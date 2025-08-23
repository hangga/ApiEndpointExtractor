package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzfg implements com.google.firebase.auth.api.internal.zzen<zzfg, zzp.zzi> {
    @Override // com.google.firebase.auth.api.internal.zzen
    public final zzkb<zzp.zzi> zza() {
        return zzp.zzi.zza();
    }

    @Override // com.google.firebase.auth.api.internal.zzen
    public final /* synthetic */ com.google.firebase.auth.api.internal.zzen zza(zzjr zzjrVar) {
        if (zzjrVar instanceof zzp.zzi) {
            return this;
        }
        throw new IllegalArgumentException("The passed proto must be an instance of GetOobConfirmationCodeResponse.");
    }
}
