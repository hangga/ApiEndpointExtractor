package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzev implements com.google.firebase.auth.api.internal.zzgb<zzp.zzf> {
    private String zza;

    public zzev(String str) {
        this.zza = Preconditions.checkNotEmpty(str);
    }

    @Override // com.google.firebase.auth.api.internal.zzgb
    public final /* synthetic */ zzjr zza() {
        return (zzp.zzf) ((zzig) zzp.zzf.zza().zza(this.zza).zzf());
    }
}
