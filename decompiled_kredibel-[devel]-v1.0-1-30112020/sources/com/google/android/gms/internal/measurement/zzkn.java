package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
abstract class zzkn<T, B> {
    zzkn() {
    }

    abstract B zza();

    abstract T zza(B b);

    abstract void zza(B b, int i, int i2);

    abstract void zza(B b, int i, long j);

    abstract void zza(B b, int i, zzgm zzgmVar);

    abstract void zza(B b, int i, T t);

    abstract void zza(T t, zzlk zzlkVar) throws IOException;

    abstract void zza(Object obj, T t);

    abstract boolean zza(zzjw zzjwVar);

    abstract T zzb(Object obj);

    abstract void zzb(B b, int i, long j);

    abstract void zzb(T t, zzlk zzlkVar) throws IOException;

    abstract void zzb(Object obj, B b);

    abstract B zzc(Object obj);

    abstract T zzc(T t, T t2);

    abstract void zzd(Object obj);

    abstract int zze(T t);

    abstract int zzf(T t);

    final boolean zza(B b, zzjw zzjwVar) throws IOException {
        int iZzb = zzjwVar.zzb();
        int i = iZzb >>> 3;
        int i2 = iZzb & 7;
        if (i2 == 0) {
            zza((zzkn<T, B>) b, i, zzjwVar.zzg());
            return true;
        }
        if (i2 == 1) {
            zzb(b, i, zzjwVar.zzi());
            return true;
        }
        if (i2 == 2) {
            zza((zzkn<T, B>) b, i, zzjwVar.zzn());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzig.zzf();
            }
            zza((zzkn<T, B>) b, i, zzjwVar.zzj());
            return true;
        }
        B bZza = zza();
        int i3 = 4 | (i << 3);
        while (zzjwVar.zza() != Integer.MAX_VALUE && zza((zzkn<T, B>) bZza, zzjwVar)) {
        }
        if (i3 != zzjwVar.zzb()) {
            throw zzig.zze();
        }
        zza((zzkn<T, B>) b, i, (int) zza((zzkn<T, B>) bZza));
        return true;
    }
}
