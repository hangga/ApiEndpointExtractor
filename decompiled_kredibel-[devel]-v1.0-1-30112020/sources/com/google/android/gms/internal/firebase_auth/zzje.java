package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzig;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzje implements zzkg {
    private static final zzjo zzb = new zzjh();
    private final zzjo zza;

    public zzje() {
        this(new zzjg(zzih.zza(), zza()));
    }

    private zzje(zzjo zzjoVar) {
        this.zza = (zzjo) zzii.zza(zzjoVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkg
    public final <T> zzkh<T> zza(Class<T> cls) {
        zzkj.zza((Class<?>) cls);
        zzjp zzjpVarZzb = this.zza.zzb(cls);
        if (zzjpVarZzb.zzb()) {
            if (zzig.class.isAssignableFrom(cls)) {
                return zzju.zza(zzkj.zzc(), zzhw.zza(), zzjpVarZzb.zzc());
            }
            return zzju.zza(zzkj.zza(), zzhw.zzb(), zzjpVarZzb.zzc());
        }
        if (zzig.class.isAssignableFrom(cls)) {
            if (zza(zzjpVarZzb)) {
                return zzjv.zza(cls, zzjpVarZzb, zzjy.zzb(), zzjb.zzb(), zzkj.zzc(), zzhw.zza(), zzjm.zzb());
            }
            return zzjv.zza(cls, zzjpVarZzb, zzjy.zzb(), zzjb.zzb(), zzkj.zzc(), null, zzjm.zzb());
        }
        if (zza(zzjpVarZzb)) {
            return zzjv.zza(cls, zzjpVarZzb, zzjy.zza(), zzjb.zza(), zzkj.zza(), zzhw.zzb(), zzjm.zza());
        }
        return zzjv.zza(cls, zzjpVarZzb, zzjy.zza(), zzjb.zza(), zzkj.zzb(), null, zzjm.zza());
    }

    private static boolean zza(zzjp zzjpVar) {
        return zzjpVar.zza() == zzig.zze.zzh;
    }

    private static zzjo zza() {
        try {
            return (zzjo) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzb;
        }
    }
}
