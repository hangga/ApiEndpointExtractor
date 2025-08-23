package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
abstract class zzkm extends zzkn {
    private boolean zzb;

    zzkm(zzkp zzkpVar) {
        super(zzkpVar);
        this.zza.zza(this);
    }

    protected abstract boolean zzd();

    final boolean zzai() {
        return this.zzb;
    }

    protected final void zzaj() {
        if (!zzai()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzak() {
        if (this.zzb) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzd();
        this.zza.zzs();
        this.zzb = true;
    }
}
