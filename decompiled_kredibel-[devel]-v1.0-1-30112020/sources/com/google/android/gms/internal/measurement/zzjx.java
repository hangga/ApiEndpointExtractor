package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
final class zzjx {
    private static final Class<?> zza = zzd();
    private static final zzkn<?, ?> zzb = zza(false);
    private static final zzkn<?, ?> zzc = zza(true);
    private static final zzkn<?, ?> zzd = new zzkp();

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzhv.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i, List<Double> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzg(i, list, z);
    }

    public static void zzb(int i, List<Float> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzf(i, list, z);
    }

    public static void zzc(int i, List<Long> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzc(i, list, z);
    }

    public static void zzd(int i, List<Long> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzd(i, list, z);
    }

    public static void zze(int i, List<Long> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzn(i, list, z);
    }

    public static void zzf(int i, List<Long> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zze(i, list, z);
    }

    public static void zzg(int i, List<Long> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzl(i, list, z);
    }

    public static void zzh(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zza(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzj(i, list, z);
    }

    public static void zzj(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzm(i, list, z);
    }

    public static void zzk(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzb(i, list, z);
    }

    public static void zzl(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzk(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzh(i, list, z);
    }

    public static void zzn(int i, List<Boolean> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzi(i, list, z);
    }

    public static void zza(int i, List<String> list, zzlk zzlkVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zza(i, list);
    }

    public static void zzb(int i, List<zzgm> list, zzlk zzlkVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzb(i, list);
    }

    public static void zza(int i, List<?> list, zzlk zzlkVar, zzjv zzjvVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zza(i, list, zzjvVar);
    }

    public static void zzb(int i, List<?> list, zzlk zzlkVar, zzjv zzjvVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlkVar.zzb(i, list, zzjvVar);
    }

    static int zza(List<Long> list) {
        int iZzd;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            iZzd = 0;
            while (i < size) {
                iZzd += zzhf.zzd(zziuVar.zzb(i));
                i++;
            }
        } else {
            iZzd = 0;
            while (i < size) {
                iZzd += zzhf.zzd(list.get(i).longValue());
                i++;
            }
        }
        return iZzd;
    }

    static int zza(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzhf.zze(i));
    }

    static int zzb(List<Long> list) {
        int iZze;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            iZze = 0;
            while (i < size) {
                iZze += zzhf.zze(zziuVar.zzb(i));
                i++;
            }
        } else {
            iZze = 0;
            while (i < size) {
                iZze += zzhf.zze(list.get(i).longValue());
                i++;
            }
        }
        return iZze;
    }

    static int zzb(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzhf.zze(i));
    }

    static int zzc(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzhf.zzf(zziuVar.zzb(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzhf.zzf(list.get(i).longValue());
                i++;
            }
        }
        return iZzf;
    }

    static int zzc(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzc(list) + (size * zzhf.zze(i));
    }

    static int zzd(List<Integer> list) {
        int iZzk;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            iZzk = 0;
            while (i < size) {
                iZzk += zzhf.zzk(zzhyVar.zzc(i));
                i++;
            }
        } else {
            iZzk = 0;
            while (i < size) {
                iZzk += zzhf.zzk(list.get(i).intValue());
                i++;
            }
        }
        return iZzk;
    }

    static int zzd(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzhf.zze(i));
    }

    static int zze(List<Integer> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzhf.zzf(zzhyVar.zzc(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzhf.zzf(list.get(i).intValue());
                i++;
            }
        }
        return iZzf;
    }

    static int zze(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzhf.zze(i));
    }

    static int zzf(List<Integer> list) {
        int iZzg;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            iZzg = 0;
            while (i < size) {
                iZzg += zzhf.zzg(zzhyVar.zzc(i));
                i++;
            }
        } else {
            iZzg = 0;
            while (i < size) {
                iZzg += zzhf.zzg(list.get(i).intValue());
                i++;
            }
        }
        return iZzg;
    }

    static int zzf(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzhf.zze(i));
    }

    static int zzg(List<Integer> list) {
        int iZzh;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            iZzh = 0;
            while (i < size) {
                iZzh += zzhf.zzh(zzhyVar.zzc(i));
                i++;
            }
        } else {
            iZzh = 0;
            while (i < size) {
                iZzh += zzhf.zzh(list.get(i).intValue());
                i++;
            }
        }
        return iZzh;
    }

    static int zzg(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzhf.zze(i));
    }

    static int zzh(List<?> list) {
        return list.size() << 2;
    }

    static int zzh(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhf.zzi(i, 0);
    }

    static int zzi(List<?> list) {
        return list.size() << 3;
    }

    static int zzi(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhf.zzg(i, 0L);
    }

    static int zzj(List<?> list) {
        return list.size();
    }

    static int zzj(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhf.zzb(i, true);
    }

    static int zza(int i, List<?> list) {
        int iZzb;
        int iZzb2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZze = zzhf.zze(i) * size;
        if (list instanceof zzin) {
            zzin zzinVar = (zzin) list;
            while (i2 < size) {
                Object objZzb = zzinVar.zzb(i2);
                if (objZzb instanceof zzgm) {
                    iZzb2 = zzhf.zzb((zzgm) objZzb);
                } else {
                    iZzb2 = zzhf.zzb((String) objZzb);
                }
                iZze += iZzb2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzgm) {
                    iZzb = zzhf.zzb((zzgm) obj);
                } else {
                    iZzb = zzhf.zzb((String) obj);
                }
                iZze += iZzb;
                i2++;
            }
        }
        return iZze;
    }

    static int zza(int i, Object obj, zzjv zzjvVar) {
        if (obj instanceof zzil) {
            return zzhf.zza(i, (zzil) obj);
        }
        return zzhf.zzb(i, (zzjg) obj, zzjvVar);
    }

    static int zza(int i, List<?> list, zzjv zzjvVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = zzhf.zze(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzil) {
                iZza = zzhf.zza((zzil) obj);
            } else {
                iZza = zzhf.zza((zzjg) obj, zzjvVar);
            }
            iZze += iZza;
        }
        return iZze;
    }

    static int zzb(int i, List<zzgm> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = size * zzhf.zze(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZze += zzhf.zzb(list.get(i2));
        }
        return iZze;
    }

    static int zzb(int i, List<zzjg> list, zzjv zzjvVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzc += zzhf.zzc(i, list.get(i2), zzjvVar);
        }
        return iZzc;
    }

    public static zzkn<?, ?> zza() {
        return zzb;
    }

    public static zzkn<?, ?> zzb() {
        return zzc;
    }

    public static zzkn<?, ?> zzc() {
        return zzd;
    }

    private static zzkn<?, ?> zza(boolean z) {
        try {
            Class<?> clsZze = zze();
            if (clsZze == null) {
                return null;
            }
            return (zzkn) clsZze.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzd() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zze() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T> void zza(zziz zzizVar, T t, T t2, long j) {
        zzkt.zza(t, j, zzizVar.zza(zzkt.zzf(t, j), zzkt.zzf(t2, j)));
    }

    static <T, FT extends zzhq<FT>> void zza(zzhk<FT> zzhkVar, T t, T t2) {
        zzho<T> zzhoVarZza = zzhkVar.zza(t2);
        if (zzhoVarZza.zza.isEmpty()) {
            return;
        }
        zzhkVar.zzb(t).zza((zzho) zzhoVarZza);
    }

    static <T, UT, UB> void zza(zzkn<UT, UB> zzknVar, T t, T t2) {
        zzknVar.zza(t, zzknVar.zzc(zzknVar.zzb(t), zzknVar.zzb(t2)));
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzic zzicVar, UB ub, zzkn<UT, UB> zzknVar) {
        UB ub2;
        int iIntValue;
        if (zzicVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            ub2 = ub;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue2 = list.get(i3).intValue();
                if (zzicVar.zza(iIntValue2)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue2));
                    }
                    i2++;
                } else {
                    ub2 = (UB) zza(i, iIntValue2, ub2, zzknVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            loop1: while (true) {
                ub2 = ub;
                while (it.hasNext()) {
                    iIntValue = it.next().intValue();
                    if (!zzicVar.zza(iIntValue)) {
                        break;
                    }
                }
                ub = (UB) zza(i, iIntValue, ub2, zzknVar);
                it.remove();
            }
        }
        return ub2;
    }

    static <UT, UB> UB zza(int i, int i2, UB ub, zzkn<UT, UB> zzknVar) {
        if (ub == null) {
            ub = zzknVar.zza();
        }
        zzknVar.zza((zzkn<UT, UB>) ub, i, i2);
        return ub;
    }
}
