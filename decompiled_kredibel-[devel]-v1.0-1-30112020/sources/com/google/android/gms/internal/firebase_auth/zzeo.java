package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzeo implements com.google.firebase.auth.api.internal.zzgb<zzp.zzl.zza> {
    private final String zza;

    public zzeo(String str) {
        this.zza = Preconditions.checkNotEmpty(str);
    }

    @Override // com.google.firebase.auth.api.internal.zzgb
    public final /* synthetic */ zzjr zza() {
        return (zzp.zzl.zza) ((zzig) zzp.zzl.zza.zza().zza(this.zza).zzf());
    }
}
