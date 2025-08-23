package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzhy implements Runnable {
    private final /* synthetic */ Boolean zza;
    private final /* synthetic */ zzhe zzb;

    zzhy(zzhe zzheVar, Boolean bool) {
        this.zzb = zzheVar;
        this.zza = bool;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zzb.zza(this.zza, true);
    }
}
