package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzfy implements com.google.firebase.auth.api.internal.zzgb<zzp.C0015zzp> {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;

    public zzfy(String str) {
        this.zzd = str;
    }

    public zzfy(String str, String str2, String str3, String str4) {
        this.zza = Preconditions.checkNotEmpty(str);
        this.zzb = Preconditions.checkNotEmpty(str2);
        this.zzc = null;
        this.zzd = str4;
    }

    @Override // com.google.firebase.auth.api.internal.zzgb
    public final /* synthetic */ zzjr zza() {
        zzp.C0015zzp.zza zzaVarZza = zzp.C0015zzp.zza();
        String str = this.zza;
        if (str != null) {
            zzaVarZza.zza(str);
        }
        String str2 = this.zzb;
        if (str2 != null) {
            zzaVarZza.zzb(str2);
        }
        String str3 = this.zzd;
        if (str3 != null) {
            zzaVarZza.zzc(str3);
        }
        return (zzp.C0015zzp) ((zzig) zzaVarZza.zzf());
    }
}
