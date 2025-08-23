package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzen implements com.google.firebase.auth.api.internal.zzgb<zzp.zza> {
    private String zza;
    private String zzb = "http://localhost";
    private final String zzc;

    public zzen(String str, String str2) {
        this.zza = Preconditions.checkNotEmpty(str);
        this.zzc = str2;
    }

    @Override // com.google.firebase.auth.api.internal.zzgb
    public final /* synthetic */ zzjr zza() {
        zzp.zza.C0012zza c0012zzaZzb = zzp.zza.zza().zza(this.zza).zzb(this.zzb);
        String str = this.zzc;
        if (str != null) {
            c0012zzaZzb.zzc(str);
        }
        return (zzp.zza) ((zzig) c0012zzaZzb.zzf());
    }
}
