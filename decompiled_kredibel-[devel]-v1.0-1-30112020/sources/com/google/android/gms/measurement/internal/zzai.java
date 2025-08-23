package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzai implements Runnable {
    private final /* synthetic */ zzgw zza;
    private final /* synthetic */ zzaj zzb;

    zzai(zzaj zzajVar, zzgw zzgwVar) {
        this.zzb = zzajVar;
        this.zza = zzgwVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zza.zzt();
        if (zzx.zza()) {
            this.zza.zzp().zza(this);
            return;
        }
        boolean zZzb = this.zzb.zzb();
        zzaj.zza(this.zzb, 0L);
        if (zZzb) {
            this.zzb.zza();
        }
    }
}
