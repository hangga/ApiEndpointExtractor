package com.google.firebase.auth.api.internal;

import android.text.TextUtils;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.internal.firebase_auth.zzfa;
import com.google.android.gms.internal.firebase_auth.zzfv;
import com.google.android.gms.internal.firebase_auth.zzfw;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzg implements zzfr<zzfv> {
    private final /* synthetic */ zzfw zza;
    private final /* synthetic */ zzfa zzb;
    private final /* synthetic */ zzee zzc;
    private final /* synthetic */ com.google.android.gms.internal.firebase_auth.zzff zzd;
    private final /* synthetic */ zzfo zze;
    private final /* synthetic */ zzb zzf;

    zzg(zzb zzbVar, zzfw zzfwVar, zzfa zzfaVar, zzee zzeeVar, com.google.android.gms.internal.firebase_auth.zzff zzffVar, zzfo zzfoVar) {
        this.zzf = zzbVar;
        this.zza = zzfwVar;
        this.zzb = zzfaVar;
        this.zzc = zzeeVar;
        this.zzd = zzffVar;
        this.zze = zzfoVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zze.zza(str);
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(zzfv zzfvVar) {
        zzfv zzfvVar2 = zzfvVar;
        if (this.zza.zza("EMAIL")) {
            this.zzb.zza((String) null);
        } else if (this.zza.zzb() != null) {
            this.zzb.zza(this.zza.zzb());
        }
        if (this.zza.zza("DISPLAY_NAME")) {
            this.zzb.zzb(null);
        } else if (this.zza.zzd() != null) {
            this.zzb.zzb(this.zza.zzd());
        }
        if (this.zza.zza("PHOTO_URL")) {
            this.zzb.zzc(null);
        } else if (this.zza.zze() != null) {
            this.zzb.zzc(this.zza.zze());
        }
        if (!TextUtils.isEmpty(this.zza.zzc())) {
            this.zzb.zzd(Base64Utils.encode("redacted".getBytes()));
        }
        List<com.google.android.gms.internal.firebase_auth.zzfj> listZzf = zzfvVar2.zzf();
        if (listZzf == null) {
            listZzf = new ArrayList<>();
        }
        this.zzb.zza(listZzf);
        zzee zzeeVar = this.zzc;
        zzb zzbVar = this.zzf;
        zzeeVar.zza(zzb.zza(this.zzd, zzfvVar2), this.zzb);
    }
}
