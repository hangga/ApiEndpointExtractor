package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzpm implements zzeb<zzpl> {
    private static zzpm zza = new zzpm();
    private final zzeb<zzpl> zzb;

    public static boolean zzb() {
        return ((zzpl) zza.zza()).zza();
    }

    private zzpm(zzeb<zzpl> zzebVar) {
        this.zzb = zzea.zza((zzeb) zzebVar);
    }

    public zzpm() {
        this(zzea.zza(new zzpo()));
    }

    @Override // com.google.android.gms.internal.measurement.zzeb
    public final /* synthetic */ zzpl zza() {
        return this.zzb.zza();
    }
}
