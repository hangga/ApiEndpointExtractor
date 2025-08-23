package com.google.android.gms.internal.firebase_auth;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public class zziw {
    private static final zzht zza = zzht.zza();
    private zzgv zzb;
    private volatile zzjr zzc;
    private volatile zzgv zzd;

    public int hashCode() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zziw)) {
            return false;
        }
        zziw zziwVar = (zziw) obj;
        zzjr zzjrVar = this.zzc;
        zzjr zzjrVar2 = zziwVar.zzc;
        if (zzjrVar == null && zzjrVar2 == null) {
            return zzc().equals(zziwVar.zzc());
        }
        if (zzjrVar != null && zzjrVar2 != null) {
            return zzjrVar.equals(zzjrVar2);
        }
        if (zzjrVar != null) {
            return zzjrVar.equals(zziwVar.zzb(zzjrVar.zzag()));
        }
        return zzb(zzjrVar2.zzag()).equals(zzjrVar2);
    }

    private final zzjr zzb(zzjr zzjrVar) {
        if (this.zzc == null) {
            synchronized (this) {
                if (this.zzc == null) {
                    try {
                        this.zzc = zzjrVar;
                        this.zzd = zzgv.zza;
                    } catch (zzir unused) {
                        this.zzc = zzjrVar;
                        this.zzd = zzgv.zza;
                    }
                }
            }
        }
        return this.zzc;
    }

    public final zzjr zza(zzjr zzjrVar) {
        zzjr zzjrVar2 = this.zzc;
        this.zzb = null;
        this.zzd = null;
        this.zzc = zzjrVar;
        return zzjrVar2;
    }

    public final int zzb() {
        if (this.zzd != null) {
            return this.zzd.zza();
        }
        if (this.zzc != null) {
            return this.zzc.zzab();
        }
        return 0;
    }

    public final zzgv zzc() {
        if (this.zzd != null) {
            return this.zzd;
        }
        synchronized (this) {
            if (this.zzd != null) {
                return this.zzd;
            }
            if (this.zzc == null) {
                this.zzd = zzgv.zza;
            } else {
                this.zzd = this.zzc.zzw();
            }
            return this.zzd;
        }
    }
}
