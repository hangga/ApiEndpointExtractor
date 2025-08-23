package com.google.firebase.auth.api.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzfk implements Runnable {
    private final /* synthetic */ zzfn zza;
    private final /* synthetic */ zzfh zzb;

    zzfk(zzfh zzfhVar, zzfn zzfnVar) {
        this.zzb = zzfhVar;
        this.zza = zzfnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzb.zza.zzi) {
            if (!this.zzb.zza.zzi.isEmpty()) {
                this.zza.zza(this.zzb.zza.zzi.get(0), new Object[0]);
            }
        }
    }
}
