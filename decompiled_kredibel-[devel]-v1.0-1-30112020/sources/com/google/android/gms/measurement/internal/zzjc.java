package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzjc implements Runnable {
    private final /* synthetic */ zzin zza;
    private final /* synthetic */ zziv zzb;

    zzjc(zziv zzivVar, zzin zzinVar) {
        this.zzb = zzivVar;
        this.zza = zzinVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        zzep zzepVar = this.zzb.zzb;
        if (zzepVar == null) {
            this.zzb.zzq().zze().zza("Failed to send current screen to service");
            return;
        }
        try {
            if (this.zza == null) {
                zzepVar.zza(0L, (String) null, (String) null, this.zzb.zzm().getPackageName());
            } else {
                zzepVar.zza(this.zza.zzc, this.zza.zza, this.zza.zzb, this.zzb.zzm().getPackageName());
            }
            this.zzb.zzaj();
        } catch (RemoteException e) {
            this.zzb.zzq().zze().zza("Failed to send current screen to the service", e);
        }
    }
}
