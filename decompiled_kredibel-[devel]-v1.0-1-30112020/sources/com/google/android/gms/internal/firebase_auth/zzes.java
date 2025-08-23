package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzes implements com.google.firebase.auth.api.internal.zzgb<zzp.zzc> {
    private String zza;

    public zzes(String str) {
        this.zza = Preconditions.checkNotEmpty(str);
    }

    @Override // com.google.firebase.auth.api.internal.zzgb
    public final /* synthetic */ zzjr zza() {
        return (zzp.zzc) ((zzig) zzp.zzc.zza().zza(this.zza).zzf());
    }
}
