package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
final class zzgp implements Runnable {
    private final /* synthetic */ zzar zza;
    private final /* synthetic */ zzn zzb;
    private final /* synthetic */ zzgc zzc;

    zzgp(zzgc zzgcVar, zzar zzarVar, zzn zznVar) {
        this.zzc = zzgcVar;
        this.zza = zzarVar;
        this.zzb = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        zzar zzarVarZzb = this.zzc.zzb(this.zza, this.zzb);
        this.zzc.zza.zzr();
        this.zzc.zza.zza(zzarVarZzb, this.zzb);
    }
}
