package com.google.android.gms.internal.firebase_auth;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzjv<T> implements zzkh<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzlf.zzc();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzjr zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzjw zzo;
    private final zzjb zzp;
    private final zzkz<?, ?> zzq;
    private final zzhv<?> zzr;
    private final zzjk zzs;

    private zzjv(int[] iArr, Object[] objArr, int i, int i2, zzjr zzjrVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzjw zzjwVar, zzjb zzjbVar, zzkz<?, ?> zzkzVar, zzhv<?> zzhvVar, zzjk zzjkVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzjrVar instanceof zzig;
        this.zzj = z;
        this.zzh = zzhvVar != null && zzhvVar.zza(zzjrVar);
        this.zzk = false;
        this.zzl = iArr2;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = zzjwVar;
        this.zzp = zzjbVar;
        this.zzq = zzkzVar;
        this.zzr = zzhvVar;
        this.zzg = zzjrVar;
        this.zzs = zzjkVar;
    }

    private static boolean zzf(int i) {
        return (i & 536870912) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0396  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static <T> com.google.android.gms.internal.firebase_auth.zzjv<T> zza(java.lang.Class<T> r33, com.google.android.gms.internal.firebase_auth.zzjp r34, com.google.android.gms.internal.firebase_auth.zzjw r35, com.google.android.gms.internal.firebase_auth.zzjb r36, com.google.android.gms.internal.firebase_auth.zzkz<?, ?> r37, com.google.android.gms.internal.firebase_auth.zzhv<?> r38, com.google.android.gms.internal.firebase_auth.zzjk r39) {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.firebase_auth.zzjv.zza(java.lang.Class, com.google.android.gms.internal.firebase_auth.zzjp, com.google.android.gms.internal.firebase_auth.zzjw, com.google.android.gms.internal.firebase_auth.zzjb, com.google.android.gms.internal.firebase_auth.zzkz, com.google.android.gms.internal.firebase_auth.zzhv, com.google.android.gms.internal.firebase_auth.zzjk):com.google.android.gms.internal.firebase_auth.zzjv");
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkh
    public final T zza() {
        return (T) this.zzo.zza(this.zzg);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c1  */
    @Override // com.google.android.gms.internal.firebase_auth.zzkh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zza(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.firebase_auth.zzjv.zza(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkh
    public final int zza(T t) {
        int i;
        int iZza;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzd = zzd(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzd;
            int iHashCode = 37;
            switch ((iZzd & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZza = zzii.zza(Double.doubleToLongBits(zzlf.zze(t, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzlf.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzii.zza(zzlf.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzii.zza(zzlf.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzlf.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzii.zza(zzlf.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzlf.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzii.zza(zzlf.zzc(t, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzlf.zzf(t, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZzf = zzlf.zzf(t, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzlf.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzlf.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzlf.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzlf.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzii.zza(zzlf.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzlf.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzii.zza(zzlf.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZzf2 = zzlf.zzf(t, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZza = zzlf.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 50:
                    i = i2 * 53;
                    iZza = zzlf.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzii.zza(Double.doubleToLongBits(zzb(t, j)));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzc(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzii.zza(zze(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzii.zza(zze(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzii.zza(zze(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzii.zza(zzf(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzlf.zzf(t, j)).hashCode();
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzlf.zzf(t, j).hashCode();
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzlf.zzf(t, j).hashCode();
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzii.zza(zze(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzii.zza(zze(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zza((zzjv<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzlf.zzf(t, j).hashCode();
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzq.zzb(t).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzr.zza(t).hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkh
    public final void zzb(T t, T t2) {
        if (t2 == null) {
            throw new NullPointerException();
        }
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzd = zzd(i);
            long j = 1048575 & iZzd;
            int i2 = this.zzc[i];
            switch ((iZzd & 267386880) >>> 20) {
                case 0:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza(t, j, zzlf.zze(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zzd(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zzb(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zzb(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zza(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zzb(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zza(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza(t, j, zzlf.zzc(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza(t, j, zzlf.zzf(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza(t, j, zzlf.zzf(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zza(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zza(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zza(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zzb(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zza(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zza((zzjv<T>) t2, i)) {
                        zzlf.zza((Object) t, j, zzlf.zzb(t2, j));
                        zzb((zzjv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zza(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzp.zza(t, t2, j);
                    break;
                case 50:
                    zzkj.zza(this.zzs, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zza((zzjv<T>) t2, i2, i)) {
                        zzlf.zza(t, j, zzlf.zzf(t2, j));
                        zzb((zzjv<T>) t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzb(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zza((zzjv<T>) t2, i2, i)) {
                        zzlf.zza(t, j, zzlf.zzf(t2, j));
                        zzb((zzjv<T>) t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzkj.zza(this.zzq, t, t2);
        if (this.zzh) {
            zzkj.zza(this.zzr, t, t2);
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzd = zzd(i) & 1048575;
        if (zza((zzjv<T>) t2, i)) {
            Object objZzf = zzlf.zzf(t, jZzd);
            Object objZzf2 = zzlf.zzf(t2, jZzd);
            if (objZzf != null && objZzf2 != null) {
                zzlf.zza(t, jZzd, zzii.zza(objZzf, objZzf2));
                zzb((zzjv<T>) t, i);
            } else if (objZzf2 != null) {
                zzlf.zza(t, jZzd, objZzf2);
                zzb((zzjv<T>) t, i);
            }
        }
    }

    private final void zzb(T t, T t2, int i) {
        int iZzd = zzd(i);
        int i2 = this.zzc[i];
        long j = iZzd & 1048575;
        if (zza((zzjv<T>) t2, i2, i)) {
            Object objZzf = zzlf.zzf(t, j);
            Object objZzf2 = zzlf.zzf(t2, j);
            if (objZzf != null && objZzf2 != null) {
                zzlf.zza(t, j, zzii.zza(objZzf, objZzf2));
                zzb((zzjv<T>) t, i2, i);
            } else if (objZzf2 != null) {
                zzlf.zza(t, j, objZzf2);
                zzb((zzjv<T>) t, i2, i);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:421:0x090c A[PHI: r5
      0x090c: PHI (r5v4 int) = 
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v13 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v14 int)
      (r5v1 int)
     binds: [B:257:0x0549, B:461:0x09ba, B:458:0x09b0, B:452:0x0994, B:449:0x0982, B:446:0x0973, B:443:0x0966, B:440:0x0959, B:436:0x094e, B:433:0x0943, B:430:0x0936, B:427:0x0929, B:424:0x0916, B:397:0x0822, B:391:0x0805, B:385:0x07e8, B:379:0x07cb, B:373:0x07ad, B:367:0x078f, B:361:0x0771, B:355:0x0753, B:349:0x0735, B:343:0x0717, B:337:0x06f9, B:331:0x06db, B:325:0x06bd, B:319:0x069f, B:314:0x066b, B:311:0x065e, B:308:0x064e, B:305:0x063e, B:302:0x062e, B:299:0x0620, B:296:0x0613, B:293:0x0607, B:287:0x05e9, B:284:0x05d5, B:281:0x05c3, B:278:0x05b3, B:275:0x05a3, B:438:0x0955, B:272:0x0596, B:269:0x0588, B:266:0x0578, B:263:0x0568, B:420:0x090b, B:260:0x0552] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.firebase_auth.zzkh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzd(T r20) {
        /*
            Method dump skipped, instructions count: 2976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.firebase_auth.zzjv.zzd(java.lang.Object):int");
    }

    private static <UT, UB> int zza(zzkz<UT, UB> zzkzVar, T t) {
        return zzkzVar.zzf(zzkzVar.zzb(t));
    }

    private static List<?> zza(Object obj, long j) {
        return (List) zzlf.zzf(obj, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.firebase_auth.zzkh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r14, com.google.android.gms.internal.firebase_auth.zzlw r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.firebase_auth.zzjv.zza(java.lang.Object, com.google.android.gms.internal.firebase_auth.zzlw):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzb(T r18, com.google.android.gms.internal.firebase_auth.zzlw r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.firebase_auth.zzjv.zzb(java.lang.Object, com.google.android.gms.internal.firebase_auth.zzlw):void");
    }

    private final <K, V> void zza(zzlw zzlwVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzlwVar.zza(i, this.zzs.zzf(zzb(i2)), this.zzs.zzb(obj));
        }
    }

    private static <UT, UB> void zza(zzkz<UT, UB> zzkzVar, T t, zzlw zzlwVar) throws IOException {
        zzkzVar.zza((zzkz<UT, UB>) zzkzVar.zzb(t), zzlwVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05dc A[LOOP:6: B:175:0x05d8->B:177:0x05dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05e9  */
    @Override // com.google.android.gms.internal.firebase_auth.zzkh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r18, com.google.android.gms.internal.firebase_auth.zzke r19, com.google.android.gms.internal.firebase_auth.zzht r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.firebase_auth.zzjv.zza(java.lang.Object, com.google.android.gms.internal.firebase_auth.zzke, com.google.android.gms.internal.firebase_auth.zzht):void");
    }

    private final zzkh zza(int i) {
        int i2 = (i / 3) << 1;
        zzkh zzkhVar = (zzkh) this.zzd[i2];
        if (zzkhVar != null) {
            return zzkhVar;
        }
        zzkh<T> zzkhVarZza = zzkd.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzkhVarZza;
        return zzkhVarZza;
    }

    private final Object zzb(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private final zzin zzc(int i) {
        return (zzin) this.zzd[((i / 3) << 1) + 1];
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkh
    public final void zzb(T t) {
        int i;
        int i2 = this.zzm;
        while (true) {
            i = this.zzn;
            if (i2 >= i) {
                break;
            }
            long jZzd = zzd(this.zzl[i2]) & 1048575;
            Object objZzf = zzlf.zzf(t, jZzd);
            if (objZzf != null) {
                zzlf.zza(t, jZzd, this.zzs.zzd(objZzf));
            }
            i2++;
        }
        int length = this.zzl.length;
        while (i < length) {
            this.zzp.zzb(t, this.zzl[i]);
            i++;
        }
        this.zzq.zzd(t);
        if (this.zzh) {
            this.zzr.zzc(t);
        }
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzkz<UT, UB> zzkzVar) {
        zzin zzinVarZzc;
        int i2 = this.zzc[i];
        Object objZzf = zzlf.zzf(obj, zzd(i) & 1048575);
        return (objZzf == null || (zzinVarZzc = zzc(i)) == null) ? ub : (UB) zza(i, i2, this.zzs.zza(objZzf), zzinVarZzc, ub, zzkzVar);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzin zzinVar, UB ub, zzkz<UT, UB> zzkzVar) {
        zzji<?, ?> zzjiVarZzf = this.zzs.zzf(zzb(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzinVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzkzVar.zza();
                }
                zzhd zzhdVarZzc = zzgv.zzc(zzjj.zza(zzjiVarZzf, next.getKey(), next.getValue()));
                try {
                    zzjj.zza(zzhdVarZzc.zzb(), zzjiVarZzf, next.getKey(), next.getValue());
                    zzkzVar.zza((zzkz<UT, UB>) ub, i2, zzhdVarZzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.firebase_auth.zzkh] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.firebase_auth.zzkh] */
    @Override // com.google.android.gms.internal.firebase_auth.zzkh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzc(T r19) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.firebase_auth.zzjv.zzc(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzkh zzkhVar) {
        return zzkhVar.zzc(zzlf.zzf(obj, i & 1048575));
    }

    private static void zza(int i, Object obj, zzlw zzlwVar) throws IOException {
        if (obj instanceof String) {
            zzlwVar.zza(i, (String) obj);
        } else {
            zzlwVar.zza(i, (zzgv) obj);
        }
    }

    private final void zza(Object obj, int i, zzke zzkeVar) throws IOException {
        if (zzf(i)) {
            zzlf.zza(obj, i & 1048575, zzkeVar.zzm());
        } else if (this.zzi) {
            zzlf.zza(obj, i & 1048575, zzkeVar.zzl());
        } else {
            zzlf.zza(obj, i & 1048575, zzkeVar.zzn());
        }
    }

    private final int zzd(int i) {
        return this.zzc[i + 1];
    }

    private final int zze(int i) {
        return this.zzc[i + 2];
    }

    private static <T> double zzb(T t, long j) {
        return ((Double) zzlf.zzf(t, j)).doubleValue();
    }

    private static <T> float zzc(T t, long j) {
        return ((Float) zzlf.zzf(t, j)).floatValue();
    }

    private static <T> int zzd(T t, long j) {
        return ((Integer) zzlf.zzf(t, j)).intValue();
    }

    private static <T> long zze(T t, long j) {
        return ((Long) zzlf.zzf(t, j)).longValue();
    }

    private static <T> boolean zzf(T t, long j) {
        return ((Boolean) zzlf.zzf(t, j)).booleanValue();
    }

    private final boolean zzc(T t, T t2, int i) {
        return zza((zzjv<T>) t, i) == zza((zzjv<T>) t2, i);
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zza((zzjv<T>) t, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zza(T t, int i) {
        int iZze = zze(i);
        long j = iZze & 1048575;
        if (j != 1048575) {
            return (zzlf.zza(t, j) & (1 << (iZze >>> 20))) != 0;
        }
        int iZzd = zzd(i);
        long j2 = iZzd & 1048575;
        switch ((iZzd & 267386880) >>> 20) {
            case 0:
                return zzlf.zze(t, j2) != 0.0d;
            case 1:
                return zzlf.zzd(t, j2) != 0.0f;
            case 2:
                return zzlf.zzb(t, j2) != 0;
            case 3:
                return zzlf.zzb(t, j2) != 0;
            case 4:
                return zzlf.zza(t, j2) != 0;
            case 5:
                return zzlf.zzb(t, j2) != 0;
            case 6:
                return zzlf.zza(t, j2) != 0;
            case 7:
                return zzlf.zzc(t, j2);
            case 8:
                Object objZzf = zzlf.zzf(t, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzgv) {
                    return !zzgv.zza.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzlf.zzf(t, j2) != null;
            case 10:
                return !zzgv.zza.equals(zzlf.zzf(t, j2));
            case 11:
                return zzlf.zza(t, j2) != 0;
            case 12:
                return zzlf.zza(t, j2) != 0;
            case 13:
                return zzlf.zza(t, j2) != 0;
            case 14:
                return zzlf.zzb(t, j2) != 0;
            case 15:
                return zzlf.zza(t, j2) != 0;
            case 16:
                return zzlf.zzb(t, j2) != 0;
            case 17:
                return zzlf.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzb(T t, int i) {
        int iZze = zze(i);
        long j = 1048575 & iZze;
        if (j == 1048575) {
            return;
        }
        zzlf.zza((Object) t, j, (1 << (iZze >>> 20)) | zzlf.zza(t, j));
    }

    private final boolean zza(T t, int i, int i2) {
        return zzlf.zza(t, (long) (zze(i2) & 1048575)) == i;
    }

    private final void zzb(T t, int i, int i2) {
        zzlf.zza((Object) t, zze(i2) & 1048575, i);
    }
}
