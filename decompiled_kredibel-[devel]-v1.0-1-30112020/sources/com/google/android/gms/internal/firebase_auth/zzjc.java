package com.google.android.gms.internal.firebase_auth;

import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzjc extends zzjb {
    private zzjc() {
        super();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjb
    final <L> List<L> zza(Object obj, long j) {
        zzio zzioVarZzc = zzc(obj, j);
        if (zzioVarZzc.zza()) {
            return zzioVarZzc;
        }
        int size = zzioVarZzc.size();
        zzio zzioVarZza = zzioVarZzc.zza(size == 0 ? 10 : size << 1);
        zzlf.zza(obj, j, zzioVarZza);
        return zzioVarZza;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjb
    final void zzb(Object obj, long j) {
        zzc(obj, j).c_();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjb
    final <E> void zza(Object obj, Object obj2, long j) {
        zzio zzioVarZzc = zzc(obj, j);
        zzio zzioVarZzc2 = zzc(obj2, j);
        int size = zzioVarZzc.size();
        int size2 = zzioVarZzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzioVarZzc.zza()) {
                zzioVarZzc = zzioVarZzc.zza(size2 + size);
            }
            zzioVarZzc.addAll(zzioVarZzc2);
        }
        if (size > 0) {
            zzioVarZzc2 = zzioVarZzc;
        }
        zzlf.zza(obj, j, zzioVarZzc2);
    }

    private static <E> zzio<E> zzc(Object obj, long j) {
        return (zzio) zzlf.zzf(obj, j);
    }
}
