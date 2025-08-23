package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhq;
import java.io.IOException;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
abstract class zzhk<T extends zzhq<T>> {
    zzhk() {
    }

    abstract int zza(Map.Entry<?, ?> entry);

    abstract zzho<T> zza(Object obj);

    abstract Object zza(zzhi zzhiVar, zzjg zzjgVar, int i);

    abstract <UT, UB> UB zza(zzjw zzjwVar, Object obj, zzhi zzhiVar, zzho<T> zzhoVar, UB ub, zzkn<UT, UB> zzknVar) throws IOException;

    abstract void zza(zzgm zzgmVar, Object obj, zzhi zzhiVar, zzho<T> zzhoVar) throws IOException;

    abstract void zza(zzjw zzjwVar, Object obj, zzhi zzhiVar, zzho<T> zzhoVar) throws IOException;

    abstract void zza(zzlk zzlkVar, Map.Entry<?, ?> entry) throws IOException;

    abstract boolean zza(zzjg zzjgVar);

    abstract zzho<T> zzb(Object obj);

    abstract void zzc(Object obj);
}
