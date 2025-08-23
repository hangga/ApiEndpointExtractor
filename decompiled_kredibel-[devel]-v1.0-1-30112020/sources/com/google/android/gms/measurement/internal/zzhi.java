package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzhi implements Runnable {
    private final /* synthetic */ zzhe zza;

    zzhi(zzhe zzheVar) {
        this.zza = zzheVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zza.zzb.zza();
    }
}
