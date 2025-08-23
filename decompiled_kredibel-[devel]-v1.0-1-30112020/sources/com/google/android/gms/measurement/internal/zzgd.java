package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzgd implements Runnable {
    private final /* synthetic */ zzhf zza;
    private final /* synthetic */ zzgb zzb;

    zzgd(zzgb zzgbVar, zzhf zzhfVar) {
        this.zzb = zzgbVar;
        this.zza = zzhfVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zzb.zza(this.zza);
        this.zzb.zza(this.zza.zzg);
    }
}
