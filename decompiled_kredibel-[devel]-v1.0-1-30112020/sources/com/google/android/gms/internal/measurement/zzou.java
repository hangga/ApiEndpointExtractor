package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzou implements zzeb<zzot> {
    private static zzou zza = new zzou();
    private final zzeb<zzot> zzb;

    public static boolean zzb() {
        return ((zzot) zza.zza()).zza();
    }

    private zzou(zzeb<zzot> zzebVar) {
        this.zzb = zzea.zza((zzeb) zzebVar);
    }

    public zzou() {
        this(zzea.zza(new zzow()));
    }

    @Override // com.google.android.gms.internal.measurement.zzeb
    public final /* synthetic */ zzot zza() {
        return this.zzb.zza();
    }
}
