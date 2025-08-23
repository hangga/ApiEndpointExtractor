package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
final class zzjk<T> implements zzjv<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzkt.zzc();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzjg zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzjo zzo;
    private final zziq zzp;
    private final zzkn<?, ?> zzq;
    private final zzhk<?> zzr;
    private final zziz zzs;

    private zzjk(int[] iArr, Object[] objArr, int i, int i2, zzjg zzjgVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzjo zzjoVar, zziq zziqVar, zzkn<?, ?> zzknVar, zzhk<?> zzhkVar, zziz zzizVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzjgVar instanceof zzhv;
        this.zzj = z;
        this.zzh = zzhkVar != null && zzhkVar.zza(zzjgVar);
        this.zzk = false;
        this.zzl = iArr2;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = zzjoVar;
        this.zzp = zziqVar;
        this.zzq = zzknVar;
        this.zzr = zzhkVar;
        this.zzg = zzjgVar;
        this.zzs = zzizVar;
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
    static <T> com.google.android.gms.internal.measurement.zzjk<T> zza(java.lang.Class<T> r33, com.google.android.gms.internal.measurement.zzje r34, com.google.android.gms.internal.measurement.zzjo r35, com.google.android.gms.internal.measurement.zziq r36, com.google.android.gms.internal.measurement.zzkn<?, ?> r37, com.google.android.gms.internal.measurement.zzhk<?> r38, com.google.android.gms.internal.measurement.zziz r39) {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.zza(java.lang.Class, com.google.android.gms.internal.measurement.zzje, com.google.android.gms.internal.measurement.zzjo, com.google.android.gms.internal.measurement.zziq, com.google.android.gms.internal.measurement.zzkn, com.google.android.gms.internal.measurement.zzhk, com.google.android.gms.internal.measurement.zziz):com.google.android.gms.internal.measurement.zzjk");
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

    @Override // com.google.android.gms.internal.measurement.zzjv
    public final T zza() {
        return (T) this.zzo.zza(this.zzg);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c1  */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zza(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.zza(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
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
                    iZza = zzhx.zza(Double.doubleToLongBits(zzkt.zze(t, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzkt.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzhx.zza(zzkt.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzhx.zza(zzkt.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzkt.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzhx.zza(zzkt.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzkt.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzhx.zza(zzkt.zzc(t, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzkt.zzf(t, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZzf = zzkt.zzf(t, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzkt.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzkt.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzkt.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzkt.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzhx.zza(zzkt.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzkt.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzhx.zza(zzkt.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZzf2 = zzkt.zzf(t, j);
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
                    iZza = zzkt.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 50:
                    i = i2 * 53;
                    iZza = zzkt.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzhx.zza(Double.doubleToLongBits(zzb(t, j)));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzc(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzhx.zza(zze(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzhx.zza(zze(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzhx.zza(zze(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzhx.zza(zzf(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzkt.zzf(t, j)).hashCode();
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkt.zzf(t, j).hashCode();
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkt.zzf(t, j).hashCode();
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzhx.zza(zze(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzhx.zza(zze(t, j));
                        i2 = i + iZza;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zza((zzjk<T>) t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkt.zzf(t, j).hashCode();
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

    @Override // com.google.android.gms.internal.measurement.zzjv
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
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza(t, j, zzkt.zze(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zzd(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zzb(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zzb(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zza(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zzb(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zza(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza(t, j, zzkt.zzc(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza(t, j, zzkt.zzf(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza(t, j, zzkt.zzf(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zza(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zza(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zza(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zzb(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zza(t2, j));
                        zzb((zzjk<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zza((zzjk<T>) t2, i)) {
                        zzkt.zza((Object) t, j, zzkt.zzb(t2, j));
                        zzb((zzjk<T>) t, i);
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
                    zzjx.zza(this.zzs, t, t2, j);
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
                    if (zza((zzjk<T>) t2, i2, i)) {
                        zzkt.zza(t, j, zzkt.zzf(t2, j));
                        zzb((zzjk<T>) t, i2, i);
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
                    if (zza((zzjk<T>) t2, i2, i)) {
                        zzkt.zza(t, j, zzkt.zzf(t2, j));
                        zzb((zzjk<T>) t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzjx.zza(this.zzq, t, t2);
        if (this.zzh) {
            zzjx.zza(this.zzr, t, t2);
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzd = zzd(i) & 1048575;
        if (zza((zzjk<T>) t2, i)) {
            Object objZzf = zzkt.zzf(t, jZzd);
            Object objZzf2 = zzkt.zzf(t2, jZzd);
            if (objZzf != null && objZzf2 != null) {
                zzkt.zza(t, jZzd, zzhx.zza(objZzf, objZzf2));
                zzb((zzjk<T>) t, i);
            } else if (objZzf2 != null) {
                zzkt.zza(t, jZzd, objZzf2);
                zzb((zzjk<T>) t, i);
            }
        }
    }

    private final void zzb(T t, T t2, int i) {
        int iZzd = zzd(i);
        int i2 = this.zzc[i];
        long j = iZzd & 1048575;
        if (zza((zzjk<T>) t2, i2, i)) {
            Object objZzf = zzkt.zzf(t, j);
            Object objZzf2 = zzkt.zzf(t2, j);
            if (objZzf != null && objZzf2 != null) {
                zzkt.zza(t, j, zzhx.zza(objZzf, objZzf2));
                zzb((zzjk<T>) t, i2, i);
            } else if (objZzf2 != null) {
                zzkt.zza(t, j, objZzf2);
                zzb((zzjk<T>) t, i2, i);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:330:0x080c A[PHI: r5
      0x080c: PHI (r5v4 int) = 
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
      (r5v16 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v17 int)
      (r5v1 int)
     binds: [B:206:0x04b5, B:368:0x08b0, B:362:0x0894, B:359:0x0882, B:356:0x0873, B:353:0x0866, B:350:0x0859, B:346:0x084e, B:343:0x0843, B:340:0x0836, B:337:0x0829, B:334:0x0816, B:307:0x0725, B:304:0x0710, B:301:0x06fb, B:298:0x06e6, B:295:0x06d1, B:292:0x06bc, B:289:0x06a6, B:286:0x0690, B:283:0x067a, B:280:0x0664, B:277:0x064e, B:274:0x0638, B:271:0x0622, B:268:0x060c, B:263:0x05d8, B:260:0x05cb, B:257:0x05bb, B:254:0x05ab, B:251:0x059b, B:248:0x058d, B:245:0x0580, B:242:0x0573, B:236:0x0555, B:233:0x0541, B:230:0x052f, B:227:0x051f, B:224:0x050f, B:348:0x0855, B:221:0x0502, B:218:0x04f4, B:215:0x04e4, B:212:0x04d4, B:329:0x080b, B:209:0x04be] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(T r19) {
        /*
            Method dump skipped, instructions count: 2728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.zzb(java.lang.Object):int");
    }

    private static <UT, UB> int zza(zzkn<UT, UB> zzknVar, T t) {
        return zzknVar.zzf(zzknVar.zzb(t));
    }

    private static List<?> zza(Object obj, long j) {
        return (List) zzkt.zzf(obj, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r14, com.google.android.gms.internal.measurement.zzlk r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.zza(java.lang.Object, com.google.android.gms.internal.measurement.zzlk):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzb(T r18, com.google.android.gms.internal.measurement.zzlk r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.zzb(java.lang.Object, com.google.android.gms.internal.measurement.zzlk):void");
    }

    private final <K, V> void zza(zzlk zzlkVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzlkVar.zza(i, this.zzs.zzf(zzb(i2)), this.zzs.zzb(obj));
        }
    }

    private static <UT, UB> void zza(zzkn<UT, UB> zzknVar, T t, zzlk zzlkVar) throws IOException {
        zzknVar.zza((zzkn<UT, UB>) zzknVar.zzb(t), zzlkVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05cb A[LOOP:5: B:163:0x05c7->B:165:0x05cb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x05d8  */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r13, com.google.android.gms.internal.measurement.zzjw r14, com.google.android.gms.internal.measurement.zzhi r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.zza(java.lang.Object, com.google.android.gms.internal.measurement.zzjw, com.google.android.gms.internal.measurement.zzhi):void");
    }

    private static zzkq zze(Object obj) {
        zzhv zzhvVar = (zzhv) obj;
        zzkq zzkqVar = zzhvVar.zzb;
        if (zzkqVar != zzkq.zza()) {
            return zzkqVar;
        }
        zzkq zzkqVarZzb = zzkq.zzb();
        zzhvVar.zzb = zzkqVarZzb;
        return zzkqVarZzb;
    }

    private static int zza(byte[] bArr, int i, int i2, zzle zzleVar, Class<?> cls, zzgl zzglVar) throws IOException {
        switch (zzjj.zza[zzleVar.ordinal()]) {
            case 1:
                int iZzb = zzgi.zzb(bArr, i, zzglVar);
                zzglVar.zzc = Boolean.valueOf(zzglVar.zzb != 0);
                return iZzb;
            case 2:
                return zzgi.zze(bArr, i, zzglVar);
            case 3:
                zzglVar.zzc = Double.valueOf(zzgi.zzc(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzglVar.zzc = Integer.valueOf(zzgi.zza(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzglVar.zzc = Long.valueOf(zzgi.zzb(bArr, i));
                return i + 8;
            case 8:
                zzglVar.zzc = Float.valueOf(zzgi.zzd(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZza = zzgi.zza(bArr, i, zzglVar);
                zzglVar.zzc = Integer.valueOf(zzglVar.zza);
                return iZza;
            case 12:
            case 13:
                int iZzb2 = zzgi.zzb(bArr, i, zzglVar);
                zzglVar.zzc = Long.valueOf(zzglVar.zzb);
                return iZzb2;
            case 14:
                return zzgi.zza(zzjr.zza().zza((Class) cls), bArr, i, i2, zzglVar);
            case 15:
                int iZza2 = zzgi.zza(bArr, i, zzglVar);
                zzglVar.zzc = Integer.valueOf(zzgy.zze(zzglVar.zza));
                return iZza2;
            case 16:
                int iZzb3 = zzgi.zzb(bArr, i, zzglVar);
                zzglVar.zzc = Long.valueOf(zzgy.zza(zzglVar.zzb));
                return iZzb3;
            case 17:
                return zzgi.zzd(bArr, i, zzglVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzgl zzglVar) throws IOException {
        int iZza;
        int iZza2 = i;
        zzid zzidVarZza = (zzid) zzb.getObject(t, j2);
        if (!zzidVarZza.zza()) {
            int size = zzidVarZza.size();
            zzidVarZza = zzidVarZza.zza(size == 0 ? 10 : size << 1);
            zzb.putObject(t, j2, zzidVarZza);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzhg zzhgVar = (zzhg) zzidVarZza;
                    int iZza3 = zzgi.zza(bArr, iZza2, zzglVar);
                    int i8 = zzglVar.zza + iZza3;
                    while (iZza3 < i8) {
                        zzhgVar.zza(zzgi.zzc(bArr, iZza3));
                        iZza3 += 8;
                    }
                    if (iZza3 == i8) {
                        return iZza3;
                    }
                    throw zzig.zza();
                }
                if (i5 == 1) {
                    zzhg zzhgVar2 = (zzhg) zzidVarZza;
                    zzhgVar2.zza(zzgi.zzc(bArr, i));
                    while (true) {
                        int i9 = iZza2 + 8;
                        if (i9 >= i2) {
                            return i9;
                        }
                        iZza2 = zzgi.zza(bArr, i9, zzglVar);
                        if (i3 != zzglVar.zza) {
                            return i9;
                        }
                        zzhgVar2.zza(zzgi.zzc(bArr, iZza2));
                    }
                }
                return iZza2;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzhu zzhuVar = (zzhu) zzidVarZza;
                    int iZza4 = zzgi.zza(bArr, iZza2, zzglVar);
                    int i10 = zzglVar.zza + iZza4;
                    while (iZza4 < i10) {
                        zzhuVar.zza(zzgi.zzd(bArr, iZza4));
                        iZza4 += 4;
                    }
                    if (iZza4 == i10) {
                        return iZza4;
                    }
                    throw zzig.zza();
                }
                if (i5 == 5) {
                    zzhu zzhuVar2 = (zzhu) zzidVarZza;
                    zzhuVar2.zza(zzgi.zzd(bArr, i));
                    while (true) {
                        int i11 = iZza2 + 4;
                        if (i11 >= i2) {
                            return i11;
                        }
                        iZza2 = zzgi.zza(bArr, i11, zzglVar);
                        if (i3 != zzglVar.zza) {
                            return i11;
                        }
                        zzhuVar2.zza(zzgi.zzd(bArr, iZza2));
                    }
                }
                return iZza2;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zziu zziuVar = (zziu) zzidVarZza;
                    int iZza5 = zzgi.zza(bArr, iZza2, zzglVar);
                    int i12 = zzglVar.zza + iZza5;
                    while (iZza5 < i12) {
                        iZza5 = zzgi.zzb(bArr, iZza5, zzglVar);
                        zziuVar.zza(zzglVar.zzb);
                    }
                    if (iZza5 == i12) {
                        return iZza5;
                    }
                    throw zzig.zza();
                }
                if (i5 == 0) {
                    zziu zziuVar2 = (zziu) zzidVarZza;
                    int iZzb = zzgi.zzb(bArr, iZza2, zzglVar);
                    zziuVar2.zza(zzglVar.zzb);
                    while (iZzb < i2) {
                        int iZza6 = zzgi.zza(bArr, iZzb, zzglVar);
                        if (i3 != zzglVar.zza) {
                            return iZzb;
                        }
                        iZzb = zzgi.zzb(bArr, iZza6, zzglVar);
                        zziuVar2.zza(zzglVar.zzb);
                    }
                    return iZzb;
                }
                return iZza2;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzgi.zza(bArr, iZza2, (zzid<?>) zzidVarZza, zzglVar);
                }
                if (i5 == 0) {
                    return zzgi.zza(i3, bArr, i, i2, (zzid<?>) zzidVarZza, zzglVar);
                }
                return iZza2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zziu zziuVar3 = (zziu) zzidVarZza;
                    int iZza7 = zzgi.zza(bArr, iZza2, zzglVar);
                    int i13 = zzglVar.zza + iZza7;
                    while (iZza7 < i13) {
                        zziuVar3.zza(zzgi.zzb(bArr, iZza7));
                        iZza7 += 8;
                    }
                    if (iZza7 == i13) {
                        return iZza7;
                    }
                    throw zzig.zza();
                }
                if (i5 == 1) {
                    zziu zziuVar4 = (zziu) zzidVarZza;
                    zziuVar4.zza(zzgi.zzb(bArr, i));
                    while (true) {
                        int i14 = iZza2 + 8;
                        if (i14 >= i2) {
                            return i14;
                        }
                        iZza2 = zzgi.zza(bArr, i14, zzglVar);
                        if (i3 != zzglVar.zza) {
                            return i14;
                        }
                        zziuVar4.zza(zzgi.zzb(bArr, iZza2));
                    }
                }
                return iZza2;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzhy zzhyVar = (zzhy) zzidVarZza;
                    int iZza8 = zzgi.zza(bArr, iZza2, zzglVar);
                    int i15 = zzglVar.zza + iZza8;
                    while (iZza8 < i15) {
                        zzhyVar.zzd(zzgi.zza(bArr, iZza8));
                        iZza8 += 4;
                    }
                    if (iZza8 == i15) {
                        return iZza8;
                    }
                    throw zzig.zza();
                }
                if (i5 == 5) {
                    zzhy zzhyVar2 = (zzhy) zzidVarZza;
                    zzhyVar2.zzd(zzgi.zza(bArr, i));
                    while (true) {
                        int i16 = iZza2 + 4;
                        if (i16 >= i2) {
                            return i16;
                        }
                        iZza2 = zzgi.zza(bArr, i16, zzglVar);
                        if (i3 != zzglVar.zza) {
                            return i16;
                        }
                        zzhyVar2.zzd(zzgi.zza(bArr, iZza2));
                    }
                }
                return iZza2;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzgk zzgkVar = (zzgk) zzidVarZza;
                    iZza = zzgi.zza(bArr, iZza2, zzglVar);
                    int i17 = zzglVar.zza + iZza;
                    while (iZza < i17) {
                        iZza = zzgi.zzb(bArr, iZza, zzglVar);
                        zzgkVar.zza(zzglVar.zzb != 0);
                    }
                    if (iZza != i17) {
                        throw zzig.zza();
                    }
                    return iZza;
                }
                if (i5 == 0) {
                    zzgk zzgkVar2 = (zzgk) zzidVarZza;
                    iZza2 = zzgi.zzb(bArr, iZza2, zzglVar);
                    zzgkVar2.zza(zzglVar.zzb != 0);
                    while (iZza2 < i2) {
                        int iZza9 = zzgi.zza(bArr, iZza2, zzglVar);
                        if (i3 == zzglVar.zza) {
                            iZza2 = zzgi.zzb(bArr, iZza9, zzglVar);
                            zzgkVar2.zza(zzglVar.zzb != 0);
                        }
                    }
                }
                return iZza2;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        iZza2 = zzgi.zza(bArr, iZza2, zzglVar);
                        int i18 = zzglVar.zza;
                        if (i18 < 0) {
                            throw zzig.zzb();
                        }
                        if (i18 == 0) {
                            zzidVarZza.add("");
                        } else {
                            zzidVarZza.add(new String(bArr, iZza2, i18, zzhx.zza));
                            iZza2 += i18;
                        }
                        while (iZza2 < i2) {
                            int iZza10 = zzgi.zza(bArr, iZza2, zzglVar);
                            if (i3 == zzglVar.zza) {
                                iZza2 = zzgi.zza(bArr, iZza10, zzglVar);
                                int i19 = zzglVar.zza;
                                if (i19 < 0) {
                                    throw zzig.zzb();
                                }
                                if (i19 == 0) {
                                    zzidVarZza.add("");
                                } else {
                                    zzidVarZza.add(new String(bArr, iZza2, i19, zzhx.zza));
                                    iZza2 += i19;
                                }
                            }
                        }
                    } else {
                        iZza2 = zzgi.zza(bArr, iZza2, zzglVar);
                        int i20 = zzglVar.zza;
                        if (i20 < 0) {
                            throw zzig.zzb();
                        }
                        if (i20 == 0) {
                            zzidVarZza.add("");
                        } else {
                            int i21 = iZza2 + i20;
                            if (!zzkw.zza(bArr, iZza2, i21)) {
                                throw zzig.zzh();
                            }
                            zzidVarZza.add(new String(bArr, iZza2, i20, zzhx.zza));
                            iZza2 = i21;
                        }
                        while (iZza2 < i2) {
                            int iZza11 = zzgi.zza(bArr, iZza2, zzglVar);
                            if (i3 == zzglVar.zza) {
                                iZza2 = zzgi.zza(bArr, iZza11, zzglVar);
                                int i22 = zzglVar.zza;
                                if (i22 < 0) {
                                    throw zzig.zzb();
                                }
                                if (i22 == 0) {
                                    zzidVarZza.add("");
                                } else {
                                    int i23 = iZza2 + i22;
                                    if (!zzkw.zza(bArr, iZza2, i23)) {
                                        throw zzig.zzh();
                                    }
                                    zzidVarZza.add(new String(bArr, iZza2, i22, zzhx.zza));
                                    iZza2 = i23;
                                }
                            }
                        }
                    }
                }
                return iZza2;
            case 27:
                if (i5 == 2) {
                    return zzgi.zza(zza(i6), i3, bArr, i, i2, zzidVarZza, zzglVar);
                }
                return iZza2;
            case 28:
                if (i5 == 2) {
                    int iZza12 = zzgi.zza(bArr, iZza2, zzglVar);
                    int i24 = zzglVar.zza;
                    if (i24 < 0) {
                        throw zzig.zzb();
                    }
                    if (i24 > bArr.length - iZza12) {
                        throw zzig.zza();
                    }
                    if (i24 == 0) {
                        zzidVarZza.add(zzgm.zza);
                    } else {
                        zzidVarZza.add(zzgm.zza(bArr, iZza12, i24));
                        iZza12 += i24;
                    }
                    while (iZza12 < i2) {
                        int iZza13 = zzgi.zza(bArr, iZza12, zzglVar);
                        if (i3 != zzglVar.zza) {
                            return iZza12;
                        }
                        iZza12 = zzgi.zza(bArr, iZza13, zzglVar);
                        int i25 = zzglVar.zza;
                        if (i25 < 0) {
                            throw zzig.zzb();
                        }
                        if (i25 > bArr.length - iZza12) {
                            throw zzig.zza();
                        }
                        if (i25 == 0) {
                            zzidVarZza.add(zzgm.zza);
                        } else {
                            zzidVarZza.add(zzgm.zza(bArr, iZza12, i25));
                            iZza12 += i25;
                        }
                    }
                    return iZza12;
                }
                return iZza2;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZza = zzgi.zza(i3, bArr, i, i2, (zzid<?>) zzidVarZza, zzglVar);
                    }
                    return iZza2;
                }
                iZza = zzgi.zza(bArr, iZza2, (zzid<?>) zzidVarZza, zzglVar);
                zzhv zzhvVar = (zzhv) t;
                zzkq zzkqVar = zzhvVar.zzb;
                if (zzkqVar == zzkq.zza()) {
                    zzkqVar = null;
                }
                zzkq zzkqVar2 = (zzkq) zzjx.zza(i4, zzidVarZza, zzc(i6), zzkqVar, this.zzq);
                if (zzkqVar2 != null) {
                    zzhvVar.zzb = zzkqVar2;
                }
                return iZza;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzhy zzhyVar3 = (zzhy) zzidVarZza;
                    int iZza14 = zzgi.zza(bArr, iZza2, zzglVar);
                    int i26 = zzglVar.zza + iZza14;
                    while (iZza14 < i26) {
                        iZza14 = zzgi.zza(bArr, iZza14, zzglVar);
                        zzhyVar3.zzd(zzgy.zze(zzglVar.zza));
                    }
                    if (iZza14 == i26) {
                        return iZza14;
                    }
                    throw zzig.zza();
                }
                if (i5 == 0) {
                    zzhy zzhyVar4 = (zzhy) zzidVarZza;
                    int iZza15 = zzgi.zza(bArr, iZza2, zzglVar);
                    zzhyVar4.zzd(zzgy.zze(zzglVar.zza));
                    while (iZza15 < i2) {
                        int iZza16 = zzgi.zza(bArr, iZza15, zzglVar);
                        if (i3 != zzglVar.zza) {
                            return iZza15;
                        }
                        iZza15 = zzgi.zza(bArr, iZza16, zzglVar);
                        zzhyVar4.zzd(zzgy.zze(zzglVar.zza));
                    }
                    return iZza15;
                }
                return iZza2;
            case 34:
            case 48:
                if (i5 == 2) {
                    zziu zziuVar5 = (zziu) zzidVarZza;
                    int iZza17 = zzgi.zza(bArr, iZza2, zzglVar);
                    int i27 = zzglVar.zza + iZza17;
                    while (iZza17 < i27) {
                        iZza17 = zzgi.zzb(bArr, iZza17, zzglVar);
                        zziuVar5.zza(zzgy.zza(zzglVar.zzb));
                    }
                    if (iZza17 == i27) {
                        return iZza17;
                    }
                    throw zzig.zza();
                }
                if (i5 == 0) {
                    zziu zziuVar6 = (zziu) zzidVarZza;
                    int iZzb2 = zzgi.zzb(bArr, iZza2, zzglVar);
                    zziuVar6.zza(zzgy.zza(zzglVar.zzb));
                    while (iZzb2 < i2) {
                        int iZza18 = zzgi.zza(bArr, iZzb2, zzglVar);
                        if (i3 != zzglVar.zza) {
                            return iZzb2;
                        }
                        iZzb2 = zzgi.zzb(bArr, iZza18, zzglVar);
                        zziuVar6.zza(zzgy.zza(zzglVar.zzb));
                    }
                    return iZzb2;
                }
                return iZza2;
            case 49:
                if (i5 == 3) {
                    zzjv zzjvVarZza = zza(i6);
                    int i28 = (i3 & (-8)) | 4;
                    iZza2 = zzgi.zza(zzjvVarZza, bArr, i, i2, i28, zzglVar);
                    zzidVarZza.add(zzglVar.zzc);
                    while (iZza2 < i2) {
                        int iZza19 = zzgi.zza(bArr, iZza2, zzglVar);
                        if (i3 == zzglVar.zza) {
                            iZza2 = zzgi.zza(zzjvVarZza, bArr, iZza19, i2, i28, zzglVar);
                            zzidVarZza.add(zzglVar.zzc);
                        }
                    }
                }
                return iZza2;
            default:
                return iZza2;
        }
    }

    private final <K, V> int zza(T t, byte[] bArr, int i, int i2, int i3, long j, zzgl zzglVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzb = zzb(i3);
        Object object = unsafe.getObject(t, j);
        if (this.zzs.zzc(object)) {
            Object objZze = this.zzs.zze(objZzb);
            this.zzs.zza(objZze, object);
            unsafe.putObject(t, j, objZze);
            object = objZze;
        }
        zzix<?, ?> zzixVarZzf = this.zzs.zzf(objZzb);
        Map<?, ?> mapZza = this.zzs.zza(object);
        int iZza = zzgi.zza(bArr, i, zzglVar);
        int i4 = zzglVar.zza;
        if (i4 < 0 || i4 > i2 - iZza) {
            throw zzig.zza();
        }
        int i5 = i4 + iZza;
        K k = zzixVarZzf.zzb;
        V v = zzixVarZzf.zzd;
        while (iZza < i5) {
            int iZza2 = iZza + 1;
            int i6 = bArr[iZza];
            if (i6 < 0) {
                iZza2 = zzgi.zza(i6, bArr, iZza2, zzglVar);
                i6 = zzglVar.zza;
            }
            int i7 = iZza2;
            int i8 = i6 >>> 3;
            int i9 = i6 & 7;
            if (i8 == 1) {
                if (i9 == zzixVarZzf.zza.zzb()) {
                    iZza = zza(bArr, i7, i2, zzixVarZzf.zza, (Class<?>) null, zzglVar);
                    k = (K) zzglVar.zzc;
                } else {
                    iZza = zzgi.zza(i6, bArr, i7, i2, zzglVar);
                }
            } else if (i8 == 2 && i9 == zzixVarZzf.zzc.zzb()) {
                iZza = zza(bArr, i7, i2, zzixVarZzf.zzc, zzixVarZzf.zzd.getClass(), zzglVar);
                v = zzglVar.zzc;
            } else {
                iZza = zzgi.zza(i6, bArr, i7, i2, zzglVar);
            }
        }
        if (iZza != i5) {
            throw zzig.zzg();
        }
        mapZza.put(k, v);
        return i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzgl zzglVar) throws IOException {
        int iZzb;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(zzgi.zzc(bArr, i)));
                    iZzb = i + 8;
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(zzgi.zzd(bArr, i)));
                    iZzb = i + 4;
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            case 53:
            case 54:
                if (i5 == 0) {
                    iZzb = zzgi.zzb(bArr, i, zzglVar);
                    unsafe.putObject(t, j, Long.valueOf(zzglVar.zzb));
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            case 55:
            case 62:
                if (i5 == 0) {
                    iZzb = zzgi.zza(bArr, i, zzglVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzglVar.zza));
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(zzgi.zzb(bArr, i)));
                    iZzb = i + 8;
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(zzgi.zza(bArr, i)));
                    iZzb = i + 4;
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            case 58:
                if (i5 == 0) {
                    iZzb = zzgi.zzb(bArr, i, zzglVar);
                    unsafe.putObject(t, j, Boolean.valueOf(zzglVar.zzb != 0));
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            case 59:
                if (i5 == 2) {
                    int iZza = zzgi.zza(bArr, i, zzglVar);
                    int i9 = zzglVar.zza;
                    if (i9 == 0) {
                        unsafe.putObject(t, j, "");
                    } else {
                        if ((i6 & 536870912) != 0 && !zzkw.zza(bArr, iZza, iZza + i9)) {
                            throw zzig.zzh();
                        }
                        unsafe.putObject(t, j, new String(bArr, iZza, i9, zzhx.zza));
                        iZza += i9;
                    }
                    unsafe.putInt(t, j2, i4);
                    return iZza;
                }
                return i;
            case 60:
                if (i5 == 2) {
                    int iZza2 = zzgi.zza(zza(i8), bArr, i, i2, zzglVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzglVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzhx.zza(object, zzglVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return iZza2;
                }
                return i;
            case 61:
                if (i5 == 2) {
                    iZzb = zzgi.zze(bArr, i, zzglVar);
                    unsafe.putObject(t, j, zzglVar.zzc);
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            case 63:
                if (i5 == 0) {
                    int iZza3 = zzgi.zza(bArr, i, zzglVar);
                    int i10 = zzglVar.zza;
                    zzic zzicVarZzc = zzc(i8);
                    if (zzicVarZzc == null || zzicVarZzc.zza(i10)) {
                        unsafe.putObject(t, j, Integer.valueOf(i10));
                        iZzb = iZza3;
                        unsafe.putInt(t, j2, i4);
                        return iZzb;
                    }
                    zze(t).zza(i3, Long.valueOf(i10));
                    return iZza3;
                }
                return i;
            case 66:
                if (i5 == 0) {
                    iZzb = zzgi.zza(bArr, i, zzglVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzgy.zze(zzglVar.zza)));
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            case 67:
                if (i5 == 0) {
                    iZzb = zzgi.zzb(bArr, i, zzglVar);
                    unsafe.putObject(t, j, Long.valueOf(zzgy.zza(zzglVar.zzb)));
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            case 68:
                if (i5 == 3) {
                    iZzb = zzgi.zza(zza(i8), bArr, i, i2, (i3 & (-8)) | 4, zzglVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, zzglVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzhx.zza(object2, zzglVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                return i;
            default:
                return i;
        }
    }

    private final zzjv zza(int i) {
        int i2 = (i / 3) << 1;
        zzjv zzjvVar = (zzjv) this.zzd[i2];
        if (zzjvVar != null) {
            return zzjvVar;
        }
        zzjv<T> zzjvVarZza = zzjr.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzjvVarZza;
        return zzjvVarZza;
    }

    private final Object zzb(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private final zzic zzc(int i) {
        return (zzic) this.zzd[((i / 3) << 1) + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x04d7, code lost:
    
        if (r0 == r4) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x04d9, code lost:
    
        r26.putInt(r11, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x04df, code lost:
    
        r0 = null;
        r1 = r8.zzm;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x04e4, code lost:
    
        if (r1 >= r8.zzn) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x04e6, code lost:
    
        r0 = (com.google.android.gms.internal.measurement.zzkq) r8.zza(r11, r8.zzl[r1], (int) r0, (com.google.android.gms.internal.measurement.zzkn<UT, int>) r8.zzq);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x04f5, code lost:
    
        if (r0 == null) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x04f7, code lost:
    
        r8.zzq.zzb(r11, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x04fc, code lost:
    
        if (r6 != 0) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0500, code lost:
    
        if (r2 != r31) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0507, code lost:
    
        throw com.google.android.gms.internal.measurement.zzig.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x050a, code lost:
    
        if (r2 > r31) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x050c, code lost:
    
        if (r3 != r6) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x050e, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0514, code lost:
    
        throw com.google.android.gms.internal.measurement.zzig.zzg();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int zza(T r28, byte[] r29, int r30, int r31, int r32, com.google.android.gms.internal.measurement.zzgl r33) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzgl):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x02fe, code lost:
    
        if (r0 == r5) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0302, code lost:
    
        r15 = r31;
        r14 = r32;
        r12 = r33;
        r13 = r35;
        r11 = r36;
        r2 = r20;
        r1 = r25;
        r6 = r27;
        r7 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0347, code lost:
    
        if (r0 == r15) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x036a, code lost:
    
        if (r0 == r15) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x036c, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0095. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r32, byte[] r33, int r34, int r35, com.google.android.gms.internal.measurement.zzgl r36) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.zzgl):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    public final void zzc(T t) {
        int i;
        int i2 = this.zzm;
        while (true) {
            i = this.zzn;
            if (i2 >= i) {
                break;
            }
            long jZzd = zzd(this.zzl[i2]) & 1048575;
            Object objZzf = zzkt.zzf(t, jZzd);
            if (objZzf != null) {
                zzkt.zza(t, jZzd, this.zzs.zzd(objZzf));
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

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzkn<UT, UB> zzknVar) {
        zzic zzicVarZzc;
        int i2 = this.zzc[i];
        Object objZzf = zzkt.zzf(obj, zzd(i) & 1048575);
        return (objZzf == null || (zzicVarZzc = zzc(i)) == null) ? ub : (UB) zza(i, i2, this.zzs.zza(objZzf), zzicVarZzc, (zzic) ub, (zzkn<UT, zzic>) zzknVar);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzic zzicVar, UB ub, zzkn<UT, UB> zzknVar) {
        zzix<?, ?> zzixVarZzf = this.zzs.zzf(zzb(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzicVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzknVar.zza();
                }
                zzgu zzguVarZzc = zzgm.zzc(zziy.zza(zzixVarZzf, next.getKey(), next.getValue()));
                try {
                    zziy.zza(zzguVarZzc.zzb(), zzixVarZzf, next.getKey(), next.getValue());
                    zzknVar.zza((zzkn<UT, UB>) ub, i2, zzguVarZzc.zza());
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
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzjv] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzjv] */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzd(T r19) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.zzd(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzjv zzjvVar) {
        return zzjvVar.zzd(zzkt.zzf(obj, i & 1048575));
    }

    private static void zza(int i, Object obj, zzlk zzlkVar) throws IOException {
        if (obj instanceof String) {
            zzlkVar.zza(i, (String) obj);
        } else {
            zzlkVar.zza(i, (zzgm) obj);
        }
    }

    private final void zza(Object obj, int i, zzjw zzjwVar) throws IOException {
        if (zzf(i)) {
            zzkt.zza(obj, i & 1048575, zzjwVar.zzm());
        } else if (this.zzi) {
            zzkt.zza(obj, i & 1048575, zzjwVar.zzl());
        } else {
            zzkt.zza(obj, i & 1048575, zzjwVar.zzn());
        }
    }

    private final int zzd(int i) {
        return this.zzc[i + 1];
    }

    private final int zze(int i) {
        return this.zzc[i + 2];
    }

    private static <T> double zzb(T t, long j) {
        return ((Double) zzkt.zzf(t, j)).doubleValue();
    }

    private static <T> float zzc(T t, long j) {
        return ((Float) zzkt.zzf(t, j)).floatValue();
    }

    private static <T> int zzd(T t, long j) {
        return ((Integer) zzkt.zzf(t, j)).intValue();
    }

    private static <T> long zze(T t, long j) {
        return ((Long) zzkt.zzf(t, j)).longValue();
    }

    private static <T> boolean zzf(T t, long j) {
        return ((Boolean) zzkt.zzf(t, j)).booleanValue();
    }

    private final boolean zzc(T t, T t2, int i) {
        return zza((zzjk<T>) t, i) == zza((zzjk<T>) t2, i);
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zza((zzjk<T>) t, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zza(T t, int i) {
        int iZze = zze(i);
        long j = iZze & 1048575;
        if (j != 1048575) {
            return (zzkt.zza(t, j) & (1 << (iZze >>> 20))) != 0;
        }
        int iZzd = zzd(i);
        long j2 = iZzd & 1048575;
        switch ((iZzd & 267386880) >>> 20) {
            case 0:
                return zzkt.zze(t, j2) != 0.0d;
            case 1:
                return zzkt.zzd(t, j2) != 0.0f;
            case 2:
                return zzkt.zzb(t, j2) != 0;
            case 3:
                return zzkt.zzb(t, j2) != 0;
            case 4:
                return zzkt.zza(t, j2) != 0;
            case 5:
                return zzkt.zzb(t, j2) != 0;
            case 6:
                return zzkt.zza(t, j2) != 0;
            case 7:
                return zzkt.zzc(t, j2);
            case 8:
                Object objZzf = zzkt.zzf(t, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzgm) {
                    return !zzgm.zza.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzkt.zzf(t, j2) != null;
            case 10:
                return !zzgm.zza.equals(zzkt.zzf(t, j2));
            case 11:
                return zzkt.zza(t, j2) != 0;
            case 12:
                return zzkt.zza(t, j2) != 0;
            case 13:
                return zzkt.zza(t, j2) != 0;
            case 14:
                return zzkt.zzb(t, j2) != 0;
            case 15:
                return zzkt.zza(t, j2) != 0;
            case 16:
                return zzkt.zzb(t, j2) != 0;
            case 17:
                return zzkt.zzf(t, j2) != null;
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
        zzkt.zza((Object) t, j, (1 << (iZze >>> 20)) | zzkt.zza(t, j));
    }

    private final boolean zza(T t, int i, int i2) {
        return zzkt.zza(t, (long) (zze(i2) & 1048575)) == i;
    }

    private final void zzb(T t, int i, int i2) {
        zzkt.zza((Object) t, zze(i2) & 1048575, i);
    }

    private final int zzg(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzb(i, 0);
    }

    private final int zza(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzb(i, i2);
    }

    private final int zzb(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }
}
