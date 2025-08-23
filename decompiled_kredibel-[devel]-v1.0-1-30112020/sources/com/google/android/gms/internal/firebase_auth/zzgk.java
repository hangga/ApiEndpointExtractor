package com.google.android.gms.internal.firebase_auth;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzgk implements com.google.firebase.auth.api.internal.zzgb<zzp.zzx> {
    private boolean zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private boolean zzg;

    private zzgk() {
    }

    public static zzgk zza(String str, String str2, boolean z) {
        zzgk zzgkVar = new zzgk();
        zzgkVar.zza = false;
        zzgkVar.zzc = Preconditions.checkNotEmpty(str);
        zzgkVar.zzd = Preconditions.checkNotEmpty(str2);
        zzgkVar.zzg = z;
        return zzgkVar;
    }

    public static zzgk zzb(String str, String str2, boolean z) {
        zzgk zzgkVar = new zzgk();
        zzgkVar.zza = false;
        zzgkVar.zzb = Preconditions.checkNotEmpty(str);
        zzgkVar.zze = Preconditions.checkNotEmpty(str2);
        zzgkVar.zzg = z;
        return zzgkVar;
    }

    public final void zza(String str) {
        this.zzf = str;
    }

    @Override // com.google.firebase.auth.api.internal.zzgb
    public final /* synthetic */ zzjr zza() {
        zzp.zzx.zza zzaVarZza = zzp.zzx.zza();
        if (!TextUtils.isEmpty(this.zze)) {
            zzaVarZza.zzd(this.zze).zzb(this.zzb);
        } else {
            zzaVarZza.zza(this.zzc).zzc(this.zzd);
        }
        String str = this.zzf;
        if (str != null) {
            zzaVarZza.zze(str);
        }
        if (!this.zzg) {
            zzaVarZza.zza(zzaa.REAUTH);
        }
        return (zzp.zzx) ((zzig) zzaVarZza.zzf());
    }
}
