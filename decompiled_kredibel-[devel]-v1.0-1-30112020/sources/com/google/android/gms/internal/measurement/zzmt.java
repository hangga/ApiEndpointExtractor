package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzmt implements zzeb<zzmw> {
    private static zzmt zza = new zzmt();
    private final zzeb<zzmw> zzb;

    public static boolean zzb() {
        return ((zzmw) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzmw) zza.zza()).zzb();
    }

    private zzmt(zzeb<zzmw> zzebVar) {
        this.zzb = zzea.zza((zzeb) zzebVar);
    }

    public zzmt() {
        this(zzea.zza(new zzmv()));
    }

    @Override // com.google.android.gms.internal.measurement.zzeb
    public final /* synthetic */ zzmw zza() {
        return this.zzb.zza();
    }
}
