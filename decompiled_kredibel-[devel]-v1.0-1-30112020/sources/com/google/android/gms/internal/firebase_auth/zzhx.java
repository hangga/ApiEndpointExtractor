package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzig;
import java.io.IOException;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzhx extends zzhv<zzig.zzc> {
    zzhx() {
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhv
    final boolean zza(zzjr zzjrVar) {
        return zzjrVar instanceof zzig.zzd;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhv
    final zzhz<zzig.zzc> zza(Object obj) {
        return ((zzig.zzd) obj).zzc;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhv
    final zzhz<zzig.zzc> zzb(Object obj) {
        zzig.zzd zzdVar = (zzig.zzd) obj;
        if (zzdVar.zzc.zzc()) {
            zzdVar.zzc = (zzhz) zzdVar.zzc.clone();
        }
        return zzdVar.zzc;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhv
    final void zzc(Object obj) {
        zza(obj).zzb();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhv
    final <UT, UB> UB zza(zzke zzkeVar, Object obj, zzht zzhtVar, zzhz<zzig.zzc> zzhzVar, UB ub, zzkz<UT, UB> zzkzVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhv
    final int zza(Map.Entry<?, ?> entry) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhv
    final void zza(zzlw zzlwVar, Map.Entry<?, ?> entry) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhv
    final Object zza(zzht zzhtVar, zzjr zzjrVar, int i) {
        return zzhtVar.zza(zzjrVar, i);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhv
    final void zza(zzke zzkeVar, Object obj, zzht zzhtVar, zzhz<zzig.zzc> zzhzVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhv
    final void zza(zzgv zzgvVar, Object obj, zzht zzhtVar, zzhz<zzig.zzc> zzhzVar) throws IOException {
        throw new NoSuchMethodError();
    }
}
