package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
final class zzit implements zzjy {
    private static final zzjd zzb = new zziw();
    private final zzjd zza;

    public zzit() {
        this(new zziv(zzhw.zza(), zza()));
    }

    private zzit(zzjd zzjdVar) {
        this.zza = (zzjd) zzhx.zza(zzjdVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.measurement.zzjy
    public final <T> zzjv<T> zza(Class<T> cls) {
        zzjx.zza((Class<?>) cls);
        zzje zzjeVarZzb = this.zza.zzb(cls);
        if (zzjeVarZzb.zzb()) {
            if (zzhv.class.isAssignableFrom(cls)) {
                return zzjm.zza(zzjx.zzc(), zzhl.zza(), zzjeVarZzb.zzc());
            }
            return zzjm.zza(zzjx.zza(), zzhl.zzb(), zzjeVarZzb.zzc());
        }
        if (zzhv.class.isAssignableFrom(cls)) {
            if (zza(zzjeVarZzb)) {
                return zzjk.zza(cls, zzjeVarZzb, zzjq.zzb(), zziq.zzb(), zzjx.zzc(), zzhl.zza(), zzjb.zzb());
            }
            return zzjk.zza(cls, zzjeVarZzb, zzjq.zzb(), zziq.zzb(), zzjx.zzc(), (zzhk<?>) null, zzjb.zzb());
        }
        if (zza(zzjeVarZzb)) {
            return zzjk.zza(cls, zzjeVarZzb, zzjq.zza(), zziq.zza(), zzjx.zza(), zzhl.zzb(), zzjb.zza());
        }
        return zzjk.zza(cls, zzjeVarZzb, zzjq.zza(), zziq.zza(), zzjx.zzb(), (zzhk<?>) null, zzjb.zza());
    }

    private static boolean zza(zzje zzjeVar) {
        return zzjeVar.zza() == zzhv.zze.zzh;
    }

    private static zzjd zza() {
        try {
            return (zzjd) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzb;
        }
    }
}
