package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzkc {
    final /* synthetic */ zzkb zza;
    private zzkf zzb;

    zzkc(zzkb zzkbVar) {
        this.zza = zzkbVar;
    }

    final void zza() {
        this.zza.zzc();
        if (this.zza.zzs().zza(zzat.zzbk) && this.zzb != null) {
            this.zza.zzc.removeCallbacks(this.zzb);
        }
        if (this.zza.zzs().zza(zzat.zzbw)) {
            this.zza.zzr().zzr.zza(false);
        }
    }

    final void zza(long j) {
        if (this.zza.zzs().zza(zzat.zzbk)) {
            this.zzb = new zzkf(this, this.zza.zzl().currentTimeMillis(), j);
            this.zza.zzc.postDelayed(this.zzb, 2000L);
        }
    }
}
