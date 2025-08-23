package com.google.android.gms.internal.firebase_auth;

import java.io.IOException;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzlb extends zzkz<zzlc, zzlc> {
    zzlb() {
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final boolean zza(zzke zzkeVar) {
        return false;
    }

    /* renamed from: zza, reason: avoid collision after fix types in other method */
    private static void zza2(Object obj, zzlc zzlcVar) {
        ((zzig) obj).zzb = zzlcVar;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final void zzd(Object obj) {
        ((zzig) obj).zzb.zzc();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ int zzf(zzlc zzlcVar) {
        return zzlcVar.zze();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ int zze(zzlc zzlcVar) {
        return zzlcVar.zzd();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ zzlc zzc(zzlc zzlcVar, zzlc zzlcVar2) {
        zzlc zzlcVar3 = zzlcVar;
        zzlc zzlcVar4 = zzlcVar2;
        return zzlcVar4.equals(zzlc.zza()) ? zzlcVar3 : zzlc.zza(zzlcVar3, zzlcVar4);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ void zzb(zzlc zzlcVar, zzlw zzlwVar) throws IOException {
        zzlcVar.zza(zzlwVar);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ void zza(zzlc zzlcVar, zzlw zzlwVar) throws IOException {
        zzlcVar.zzb(zzlwVar);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ void zzb(Object obj, zzlc zzlcVar) {
        zza2(obj, zzlcVar);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ zzlc zzc(Object obj) {
        zzlc zzlcVar = ((zzig) obj).zzb;
        if (zzlcVar != zzlc.zza()) {
            return zzlcVar;
        }
        zzlc zzlcVarZzb = zzlc.zzb();
        zza2(obj, zzlcVarZzb);
        return zzlcVarZzb;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ zzlc zzb(Object obj) {
        return ((zzig) obj).zzb;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* bridge */ /* synthetic */ void zza(Object obj, zzlc zzlcVar) {
        zza2(obj, zzlcVar);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ zzlc zza(zzlc zzlcVar) {
        zzlc zzlcVar2 = zzlcVar;
        zzlcVar2.zzc();
        return zzlcVar2;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ zzlc zza() {
        return zzlc.zzb();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ void zza(zzlc zzlcVar, int i, zzlc zzlcVar2) {
        zzlcVar.zza((i << 3) | 3, zzlcVar2);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ void zza(zzlc zzlcVar, int i, zzgv zzgvVar) {
        zzlcVar.zza((i << 3) | 2, zzgvVar);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ void zzb(zzlc zzlcVar, int i, long j) {
        zzlcVar.zza((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ void zza(zzlc zzlcVar, int i, int i2) {
        zzlcVar.zza((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkz
    final /* synthetic */ void zza(zzlc zzlcVar, int i, long j) {
        zzlcVar.zza(i << 3, Long.valueOf(j));
    }
}
