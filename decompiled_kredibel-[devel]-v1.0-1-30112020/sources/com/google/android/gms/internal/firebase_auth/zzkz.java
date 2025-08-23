package com.google.android.gms.internal.firebase_auth;

import java.io.IOException;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
abstract class zzkz<T, B> {
    zzkz() {
    }

    abstract B zza();

    abstract T zza(B b);

    abstract void zza(B b, int i, int i2);

    abstract void zza(B b, int i, long j);

    abstract void zza(B b, int i, zzgv zzgvVar);

    abstract void zza(B b, int i, T t);

    abstract void zza(T t, zzlw zzlwVar) throws IOException;

    abstract void zza(Object obj, T t);

    abstract boolean zza(zzke zzkeVar);

    abstract T zzb(Object obj);

    abstract void zzb(B b, int i, long j);

    abstract void zzb(T t, zzlw zzlwVar) throws IOException;

    abstract void zzb(Object obj, B b);

    abstract B zzc(Object obj);

    abstract T zzc(T t, T t2);

    abstract void zzd(Object obj);

    abstract int zze(T t);

    abstract int zzf(T t);

    final boolean zza(B b, zzke zzkeVar) throws IOException {
        int iZzb = zzkeVar.zzb();
        int i = iZzb >>> 3;
        int i2 = iZzb & 7;
        if (i2 == 0) {
            zza((zzkz<T, B>) b, i, zzkeVar.zzg());
            return true;
        }
        if (i2 == 1) {
            zzb(b, i, zzkeVar.zzi());
            return true;
        }
        if (i2 == 2) {
            zza((zzkz<T, B>) b, i, zzkeVar.zzn());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzir.zzf();
            }
            zza((zzkz<T, B>) b, i, zzkeVar.zzj());
            return true;
        }
        B bZza = zza();
        int i3 = 4 | (i << 3);
        while (zzkeVar.zza() != Integer.MAX_VALUE && zza((zzkz<T, B>) bZza, zzkeVar)) {
        }
        if (i3 != zzkeVar.zzb()) {
            throw zzir.zze();
        }
        zza((zzkz<T, B>) b, i, (int) zza((zzkz<T, B>) bZza));
        return true;
    }
}
