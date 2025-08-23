package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzig;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzkw extends zzig<zzkw, zza> implements zzjt {
    private static final zzkw zze;
    private static volatile zzkb<zzkw> zzf;
    private long zzc;
    private int zzd;

    private zzkw() {
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zza extends zzig.zzb<zzkw, zza> implements zzjt {
        private zza() {
            super(zzkw.zze);
        }

        /* synthetic */ zza(zzky zzkyVar) {
            this();
        }
    }

    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzig
    protected final Object zza(int i, Object obj, Object obj2) {
        zzky zzkyVar = null;
        switch (zzky.zza[i - 1]) {
            case 1:
                return new zzkw();
            case 2:
                return new zza(zzkyVar);
            case 3:
                return zza(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzc", "zzd"});
            case 4:
                return zze;
            case 5:
                zzkb<zzkw> zzaVar = zzf;
                if (zzaVar == null) {
                    synchronized (zzkw.class) {
                        zzaVar = zzf;
                        if (zzaVar == null) {
                            zzaVar = new zzig.zza<>(zze);
                            zzf = zzaVar;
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

    public static zzkw zzb() {
        return zze;
    }

    static {
        zzkw zzkwVar = new zzkw();
        zze = zzkwVar;
        zzig.zza((Class<zzkw>) zzkw.class, zzkwVar);
    }
}
