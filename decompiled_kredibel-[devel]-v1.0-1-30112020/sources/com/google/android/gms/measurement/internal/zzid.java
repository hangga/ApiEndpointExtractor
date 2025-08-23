package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzid implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ zzhe zzb;

    zzid(zzhe zzheVar, boolean z) {
        this.zzb = zzheVar;
        this.zza = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        boolean zZzaa = this.zzb.zzy.zzaa();
        boolean zZzz = this.zzb.zzy.zzz();
        this.zzb.zzy.zza(this.zza);
        if (zZzz == this.zza) {
            this.zzb.zzy.zzq().zzw().zza("Default data collection state already set to", Boolean.valueOf(this.zza));
        }
        if (this.zzb.zzy.zzaa() == zZzaa || this.zzb.zzy.zzaa() != this.zzb.zzy.zzz()) {
            this.zzb.zzy.zzq().zzj().zza("Default data collection is different than actual status", Boolean.valueOf(this.zza), Boolean.valueOf(zZzaa));
        }
        this.zzb.zzal();
    }
}
