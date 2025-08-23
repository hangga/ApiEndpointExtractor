package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
final class zzjz implements Runnable {
    private final /* synthetic */ zzkp zza;
    private final /* synthetic */ Runnable zzb;

    zzjz(zzju zzjuVar, zzkp zzkpVar, Runnable runnable) {
        this.zza = zzkpVar;
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzr();
        this.zza.zza(this.zzb);
        this.zza.zzo();
    }
}
