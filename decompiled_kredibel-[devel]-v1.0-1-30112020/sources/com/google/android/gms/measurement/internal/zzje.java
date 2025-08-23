package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzje extends zzaj {
    private final /* synthetic */ zziv zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzje(zziv zzivVar, zzgw zzgwVar) {
        super(zzgwVar);
        this.zza = zzivVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzaj
    public final void zza() throws IllegalStateException {
        this.zza.zzq().zzh().zza("Tasks have been queued for a long time");
    }
}
