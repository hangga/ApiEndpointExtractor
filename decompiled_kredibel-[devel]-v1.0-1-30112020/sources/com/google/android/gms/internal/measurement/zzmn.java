package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzmn implements zzeb<zzmq> {
    private static zzmn zza = new zzmn();
    private final zzeb<zzmq> zzb;

    public static boolean zzb() {
        return ((zzmq) zza.zza()).zza();
    }

    public static boolean zzc() {
        return ((zzmq) zza.zza()).zzb();
    }

    private zzmn(zzeb<zzmq> zzebVar) {
        this.zzb = zzea.zza((zzeb) zzebVar);
    }

    public zzmn() {
        this(zzea.zza(new zzmp()));
    }

    @Override // com.google.android.gms.internal.measurement.zzeb
    public final /* synthetic */ zzmq zza() {
        return this.zzb.zza();
    }
}
