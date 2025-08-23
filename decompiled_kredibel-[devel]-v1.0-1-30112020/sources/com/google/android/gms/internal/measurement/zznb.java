package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zznb implements zznc {
    private static final zzdc<Boolean> zza = new zzdl(zzdd.zza("com.google.android.gms.measurement")).zza("measurement.service.use_appinfo_modified", false);

    @Override // com.google.android.gms.internal.measurement.zznc
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zznc
    public final boolean zzb() {
        return zza.zzc().booleanValue();
    }
}
