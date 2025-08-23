package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzfw;
import com.google.firebase.auth.UserProfileChangeRequest;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzah implements zzfr<com.google.android.gms.internal.firebase_auth.zzff> {
    private final /* synthetic */ UserProfileChangeRequest zza;
    private final /* synthetic */ zzee zzb;
    private final /* synthetic */ zzb zzc;

    zzah(zzb zzbVar, UserProfileChangeRequest userProfileChangeRequest, zzee zzeeVar) {
        this.zzc = zzbVar;
        this.zza = userProfileChangeRequest;
        this.zzb = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zzb.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        com.google.android.gms.internal.firebase_auth.zzff zzffVar2 = zzffVar;
        zzfw zzfwVar = new zzfw();
        zzfwVar.zzb(zzffVar2.zzd());
        if (this.zza.zzb() || this.zza.getDisplayName() != null) {
            zzfwVar.zze(this.zza.getDisplayName());
        }
        if (this.zza.zzc() || this.zza.getPhotoUri() != null) {
            zzfwVar.zzf(this.zza.zza());
        }
        this.zzc.zza(this.zzb, zzffVar2, zzfwVar, this);
    }
}
