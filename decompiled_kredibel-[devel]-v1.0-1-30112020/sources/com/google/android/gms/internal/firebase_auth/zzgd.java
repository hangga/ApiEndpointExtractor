package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzgd implements com.google.firebase.auth.api.internal.zzgb<zzp.zzt> {
    private String zza;
    private String zzb;

    public zzgd(String str, String str2) {
        this.zza = Preconditions.checkNotEmpty(str);
        this.zzb = str2;
    }

    @Override // com.google.firebase.auth.api.internal.zzgb
    public final /* synthetic */ zzjr zza() {
        zzp.zzt.zza zzaVarZza = zzp.zzt.zza().zza(this.zza).zza(true);
        String str = this.zzb;
        if (str != null) {
            zzaVarZza.zzb(str);
        }
        return (zzp.zzt) ((zzig) zzaVarZza.zzf());
    }
}
