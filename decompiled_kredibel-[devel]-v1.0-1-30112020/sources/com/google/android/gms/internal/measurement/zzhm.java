package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;
import java.io.IOException;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
final class zzhm extends zzhk<zzhv.zzc> {
    zzhm() {
    }

    @Override // com.google.android.gms.internal.measurement.zzhk
    final boolean zza(zzjg zzjgVar) {
        return zzjgVar instanceof zzhv.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzhk
    final zzho<zzhv.zzc> zza(Object obj) {
        return ((zzhv.zzd) obj).zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzhk
    final zzho<zzhv.zzc> zzb(Object obj) {
        return ((zzhv.zzd) obj).zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzhk
    final void zzc(Object obj) {
        zza(obj).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzhk
    final <UT, UB> UB zza(zzjw zzjwVar, Object obj, zzhi zzhiVar, zzho<zzhv.zzc> zzhoVar, UB ub, zzkn<UT, UB> zzknVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.zzhk
    final int zza(Map.Entry<?, ?> entry) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.zzhk
    final void zza(zzlk zzlkVar, Map.Entry<?, ?> entry) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.zzhk
    final Object zza(zzhi zzhiVar, zzjg zzjgVar, int i) {
        return zzhiVar.zza(zzjgVar, i);
    }

    @Override // com.google.android.gms.internal.measurement.zzhk
    final void zza(zzjw zzjwVar, Object obj, zzhi zzhiVar, zzho<zzhv.zzc> zzhoVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.zzhk
    final void zza(zzgm zzgmVar, Object obj, zzhi zzhiVar, zzho<zzhv.zzc> zzhoVar) throws IOException {
        throw new NoSuchMethodError();
    }
}
