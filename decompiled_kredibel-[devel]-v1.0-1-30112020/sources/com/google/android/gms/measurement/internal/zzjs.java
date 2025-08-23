package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzjs implements Runnable {
    private final /* synthetic */ zzjp zza;

    zzjs(zzjp zzjpVar) {
        this.zza = zzjpVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        zziv.zza(this.zza.zza, (zzep) null);
        this.zza.zza.zzam();
    }
}
