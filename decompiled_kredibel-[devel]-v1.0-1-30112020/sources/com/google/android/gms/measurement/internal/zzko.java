package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
final class zzko implements Runnable {
    private final /* synthetic */ zzku zza;
    private final /* synthetic */ zzkp zzb;

    zzko(zzkp zzkpVar, zzku zzkuVar) {
        this.zzb = zzkpVar;
        this.zza = zzkuVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zzb.zza(this.zza);
        this.zzb.zza();
    }
}
