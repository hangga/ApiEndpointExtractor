package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzop implements zzeb<zzos> {
    private static zzop zza = new zzop();
    private final zzeb<zzos> zzb;

    public static boolean zzb() {
        return ((zzos) zza.zza()).zza();
    }

    private zzop(zzeb<zzos> zzebVar) {
        this.zzb = zzea.zza((zzeb) zzebVar);
    }

    public zzop() {
        this(zzea.zza(new zzor()));
    }

    @Override // com.google.android.gms.internal.measurement.zzeb
    public final /* synthetic */ zzos zza() {
        return this.zzb.zza();
    }
}
