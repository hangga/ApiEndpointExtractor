package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
final class zzgg implements Runnable {
    private final /* synthetic */ zzw zza;
    private final /* synthetic */ zzgc zzb;

    zzgg(zzgc zzgcVar, zzw zzwVar) {
        this.zzb = zzgcVar;
        this.zza = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zzb.zza.zzr();
        if (this.zza.zzc.zza() == null) {
            this.zzb.zza.zzb(this.zza);
        } else {
            this.zzb.zza.zza(this.zza);
        }
    }
}
