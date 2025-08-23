package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzig;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzr extends zzig<zzr, zza> implements zzjt {
    private static final zzr zzk;
    private static volatile zzkb<zzr> zzl;
    private int zzc;
    private Object zze;
    private Object zzg;
    private zzkw zzj;
    private int zzd = 0;
    private int zzf = 0;
    private String zzh = "";
    private String zzi = "";

    private zzr() {
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zza extends zzig.zzb<zzr, zza> implements zzjt {
        private zza() {
            super(zzr.zzk);
        }

        /* synthetic */ zza(zzs zzsVar) {
            this();
        }
    }

    public final String zza() {
        return this.zzd == 1 ? (String) this.zze : "";
    }

    public final String zzb() {
        return this.zzh;
    }

    public final String zzc() {
        return this.zzi;
    }

    public final zzkw zzd() {
        zzkw zzkwVar = this.zzj;
        return zzkwVar == null ? zzkw.zzb() : zzkwVar;
    }

    public final String zze() {
        return this.zzf == 5 ? (String) this.zzg : "";
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzig
    protected final Object zza(int i, Object obj, Object obj2) {
        zzs zzsVar = null;
        switch (zzs.zza[i - 1]) {
            case 1:
                return new zzr();
            case 2:
                return new zza(zzsVar);
            case 3:
                return zza(zzk, "\u0001\u0005\u0002\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ျ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003\u0005ျ\u0001", new Object[]{"zze", "zzd", "zzg", "zzf", "zzc", "zzh", "zzi", "zzj"});
            case 4:
                return zzk;
            case 5:
                zzkb<zzr> zzaVar = zzl;
                if (zzaVar == null) {
                    synchronized (zzr.class) {
                        zzaVar = zzl;
                        if (zzaVar == null) {
                            zzaVar = new zzig.zza<>(zzk);
                            zzl = zzaVar;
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

    public static zzr zzf() {
        return zzk;
    }

    static {
        zzr zzrVar = new zzr();
        zzk = zzrVar;
        zzig.zza((Class<zzr>) zzr.class, zzrVar);
    }
}
