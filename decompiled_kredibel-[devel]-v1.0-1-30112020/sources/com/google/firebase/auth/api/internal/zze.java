package com.google.firebase.auth.api.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zze implements zzfr<com.google.android.gms.internal.firebase_auth.zzeu> {
    private final /* synthetic */ zzee zza;
    private final /* synthetic */ zzb zzb;

    zze(zzb zzbVar, zzee zzeeVar) {
        this.zzb = zzbVar;
        this.zza = zzeeVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzeu zzeuVar) {
        com.google.android.gms.internal.firebase_auth.zzeu zzeuVar2 = zzeuVar;
        if (!zzeuVar2.zzh()) {
            this.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzff(zzeuVar2.zzc(), zzeuVar2.zzb(), Long.valueOf(zzeuVar2.zze()), "Bearer"), null, null, Boolean.valueOf(zzeuVar2.zzd()), null, this.zza, this);
        } else if (this.zzb.zzc.zzb()) {
            this.zza.zza(new com.google.android.gms.internal.firebase_auth.zzem(zzeuVar2.zzg(), zzeuVar2.zzf(), null));
        } else {
            zzb.zza.e("Need to do multi-factor auth, but either the SDK does not support it, or the flag is disabled.", new Object[0]);
            zza("REQUIRES_SECOND_FACTOR_AUTH");
        }
    }
}
