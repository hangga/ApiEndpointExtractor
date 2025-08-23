package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzlv;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzew implements com.google.firebase.auth.api.internal.zzgb<zzlv.zza> {
    private String zza = zzet.REFRESH_TOKEN.toString();
    private String zzb;

    public zzew(String str) {
        this.zzb = Preconditions.checkNotEmpty(str);
    }

    @Override // com.google.firebase.auth.api.internal.zzgb
    public final /* synthetic */ zzjr zza() {
        return (zzlv.zza) ((zzig) zzlv.zza.zza().zza(this.zza).zzb(this.zzb).zzf());
    }
}
