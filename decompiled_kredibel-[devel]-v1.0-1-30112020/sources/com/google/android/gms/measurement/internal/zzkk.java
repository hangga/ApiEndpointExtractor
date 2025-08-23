package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
final class zzkk extends zzaj {
    private final /* synthetic */ zzkp zza;
    private final /* synthetic */ zzkl zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzkk(zzkl zzklVar, zzgw zzgwVar, zzkp zzkpVar) {
        super(zzgwVar);
        this.zzb = zzklVar;
        this.zza = zzkpVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzaj
    public final void zza() throws IllegalStateException {
        this.zzb.zze();
        this.zzb.zzq().zzw().zza("Starting upload from DelayedRunnable");
        this.zza.zzo();
    }
}
