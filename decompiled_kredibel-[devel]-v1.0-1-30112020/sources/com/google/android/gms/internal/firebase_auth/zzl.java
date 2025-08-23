package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzig;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzl extends zzig<zzl, zza> implements zzjt {
    private static final zzl zzf;
    private static volatile zzkb<zzl> zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    private zzl() {
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zza extends zzig.zzb<zzl, zza> implements zzjt {
        private zza() {
            super(zzl.zzf);
        }

        /* synthetic */ zza(zzn zznVar) {
            this();
        }
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzig
    protected final Object zza(int i, Object obj, Object obj2) {
        zzn zznVar = null;
        switch (zzn.zza[i - 1]) {
            case 1:
                return new zzl();
            case 2:
                return new zza(zznVar);
            case 3:
                return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                zzkb<zzl> zzaVar = zzg;
                if (zzaVar == null) {
                    synchronized (zzl.class) {
                        zzaVar = zzg;
                        if (zzaVar == null) {
                            zzaVar = new zzig.zza<>(zzf);
                            zzg = zzaVar;
                        }
                    }
                }
                return zzaVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        zzl zzlVar = new zzl();
        zzf = zzlVar;
        zzig.zza((Class<zzl>) zzl.class, zzlVar);
    }
}
