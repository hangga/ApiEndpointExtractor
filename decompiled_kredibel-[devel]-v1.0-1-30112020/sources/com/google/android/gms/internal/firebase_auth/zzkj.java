package com.google.android.gms.internal.firebase_auth;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzkj {
    private static final Class<?> zza = zzd();
    private static final zzkz<?, ?> zzb = zza(false);
    private static final zzkz<?, ?> zzc = zza(true);
    private static final zzkz<?, ?> zzd = new zzlb();

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzig.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i, List<Double> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzg(i, list, z);
    }

    public static void zzb(int i, List<Float> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzf(i, list, z);
    }

    public static void zzc(int i, List<Long> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzc(i, list, z);
    }

    public static void zzd(int i, List<Long> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzd(i, list, z);
    }

    public static void zze(int i, List<Long> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzn(i, list, z);
    }

    public static void zzf(int i, List<Long> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zze(i, list, z);
    }

    public static void zzg(int i, List<Long> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzl(i, list, z);
    }

    public static void zzh(int i, List<Integer> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zza(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzj(i, list, z);
    }

    public static void zzj(int i, List<Integer> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzm(i, list, z);
    }

    public static void zzk(int i, List<Integer> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzb(i, list, z);
    }

    public static void zzl(int i, List<Integer> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzk(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzh(i, list, z);
    }

    public static void zzn(int i, List<Boolean> list, zzlw zzlwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzi(i, list, z);
    }

    public static void zza(int i, List<String> list, zzlw zzlwVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zza(i, list);
    }

    public static void zzb(int i, List<zzgv> list, zzlw zzlwVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzb(i, list);
    }

    public static void zza(int i, List<?> list, zzlw zzlwVar, zzkh zzkhVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zza(i, list, zzkhVar);
    }

    public static void zzb(int i, List<?> list, zzlw zzlwVar, zzkh zzkhVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlwVar.zzb(i, list, zzkhVar);
    }

    static int zza(List<Long> list) {
        int iZzd;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjf) {
            zzjf zzjfVar = (zzjf) list;
            iZzd = 0;
            while (i < size) {
                iZzd += zzhq.zzd(zzjfVar.zzb(i));
                i++;
            }
        } else {
            iZzd = 0;
            while (i < size) {
                iZzd += zzhq.zzd(list.get(i).longValue());
                i++;
            }
        }
        return iZzd;
    }

    static int zza(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzhq.zze(i));
    }

    static int zzb(List<Long> list) {
        int iZze;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjf) {
            zzjf zzjfVar = (zzjf) list;
            iZze = 0;
            while (i < size) {
                iZze += zzhq.zze(zzjfVar.zzb(i));
                i++;
            }
        } else {
            iZze = 0;
            while (i < size) {
                iZze += zzhq.zze(list.get(i).longValue());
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
        return zzb(list) + (size * zzhq.zze(i));
    }

    static int zzc(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjf) {
            zzjf zzjfVar = (zzjf) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzhq.zzf(zzjfVar.zzb(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzhq.zzf(list.get(i).longValue());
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
        return zzc(list) + (size * zzhq.zze(i));
    }

    static int zzd(List<Integer> list) {
        int iZzk;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzij) {
            zzij zzijVar = (zzij) list;
            iZzk = 0;
            while (i < size) {
                iZzk += zzhq.zzk(zzijVar.zzc(i));
                i++;
            }
        } else {
            iZzk = 0;
            while (i < size) {
                iZzk += zzhq.zzk(list.get(i).intValue());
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
        return zzd(list) + (size * zzhq.zze(i));
    }

    static int zze(List<Integer> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzij) {
            zzij zzijVar = (zzij) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzhq.zzf(zzijVar.zzc(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzhq.zzf(list.get(i).intValue());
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
        return zze(list) + (size * zzhq.zze(i));
    }

    static int zzf(List<Integer> list) {
        int iZzg;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzij) {
            zzij zzijVar = (zzij) list;
            iZzg = 0;
            while (i < size) {
                iZzg += zzhq.zzg(zzijVar.zzc(i));
                i++;
            }
        } else {
            iZzg = 0;
            while (i < size) {
                iZzg += zzhq.zzg(list.get(i).intValue());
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
        return zzf(list) + (size * zzhq.zze(i));
    }

    static int zzg(List<Integer> list) {
        int iZzh;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzij) {
            zzij zzijVar = (zzij) list;
            iZzh = 0;
            while (i < size) {
                iZzh += zzhq.zzh(zzijVar.zzc(i));
                i++;
            }
        } else {
            iZzh = 0;
            while (i < size) {
                iZzh += zzhq.zzh(list.get(i).intValue());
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
        return zzg(list) + (size * zzhq.zze(i));
    }

    static int zzh(List<?> list) {
        return list.size() << 2;
    }

    static int zzh(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhq.zzi(i, 0);
    }

    static int zzi(List<?> list) {
        return list.size() << 3;
    }

    static int zzi(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhq.zzg(i, 0L);
    }

    static int zzj(List<?> list) {
        return list.size();
    }

    static int zzj(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhq.zzb(i, true);
    }

    static int zza(int i, List<?> list) {
        int iZzb;
        int iZzb2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZze = zzhq.zze(i) * size;
        if (list instanceof zziy) {
            zziy zziyVar = (zziy) list;
            while (i2 < size) {
                Object objZzb = zziyVar.zzb(i2);
                if (objZzb instanceof zzgv) {
                    iZzb2 = zzhq.zzb((zzgv) objZzb);
                } else {
                    iZzb2 = zzhq.zzb((String) objZzb);
                }
                iZze += iZzb2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzgv) {
                    iZzb = zzhq.zzb((zzgv) obj);
                } else {
                    iZzb = zzhq.zzb((String) obj);
                }
                iZze += iZzb;
                i2++;
            }
        }
        return iZze;
    }

    static int zza(int i, Object obj, zzkh zzkhVar) {
        if (obj instanceof zziw) {
            return zzhq.zza(i, (zziw) obj);
        }
        return zzhq.zzb(i, (zzjr) obj, zzkhVar);
    }

    static int zza(int i, List<?> list, zzkh zzkhVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = zzhq.zze(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zziw) {
                iZza = zzhq.zza((zziw) obj);
            } else {
                iZza = zzhq.zza((zzjr) obj, zzkhVar);
            }
            iZze += iZza;
        }
        return iZze;
    }

    static int zzb(int i, List<zzgv> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = size * zzhq.zze(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZze += zzhq.zzb(list.get(i2));
        }
        return iZze;
    }

    static int zzb(int i, List<zzjr> list, zzkh zzkhVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzc += zzhq.zzc(i, list.get(i2), zzkhVar);
        }
        return iZzc;
    }

    public static zzkz<?, ?> zza() {
        return zzb;
    }

    public static zzkz<?, ?> zzb() {
        return zzc;
    }

    public static zzkz<?, ?> zzc() {
        return zzd;
    }

    private static zzkz<?, ?> zza(boolean z) {
        try {
            Class<?> clsZze = zze();
            if (clsZze == null) {
                return null;
            }
            return (zzkz) clsZze.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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

    static <T> void zza(zzjk zzjkVar, T t, T t2, long j) {
        zzlf.zza(t, j, zzjkVar.zza(zzlf.zzf(t, j), zzlf.zzf(t2, j)));
    }

    static <T, FT extends zzib<FT>> void zza(zzhv<FT> zzhvVar, T t, T t2) {
        zzhz<T> zzhzVarZza = zzhvVar.zza(t2);
        if (zzhzVarZza.zza.isEmpty()) {
            return;
        }
        zzhvVar.zzb(t).zza((zzhz) zzhzVarZza);
    }

    static <T, UT, UB> void zza(zzkz<UT, UB> zzkzVar, T t, T t2) {
        zzkzVar.zza(t, zzkzVar.zzc(zzkzVar.zzb(t), zzkzVar.zzb(t2)));
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzin zzinVar, UB ub, zzkz<UT, UB> zzkzVar) {
        UB ub2;
        int iIntValue;
        if (zzinVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            ub2 = ub;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue2 = list.get(i3).intValue();
                if (zzinVar.zza(iIntValue2)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue2));
                    }
                    i2++;
                } else {
                    ub2 = (UB) zza(i, iIntValue2, ub2, zzkzVar);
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
                    if (!zzinVar.zza(iIntValue)) {
                        break;
                    }
                }
                ub = (UB) zza(i, iIntValue, ub2, zzkzVar);
                it.remove();
            }
        }
        return ub2;
    }

    static <UT, UB> UB zza(int i, int i2, UB ub, zzkz<UT, UB> zzkzVar) {
        if (ub == null) {
            ub = zzkzVar.zza();
        }
        zzkzVar.zza((zzkz<UT, UB>) ub, i, i2);
        return ub;
    }
}
