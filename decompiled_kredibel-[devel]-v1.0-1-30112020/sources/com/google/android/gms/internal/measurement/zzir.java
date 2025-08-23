package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
final class zzir extends zziq {
    private zzir() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    final <L> List<L> zza(Object obj, long j) {
        zzid zzidVarZzc = zzc(obj, j);
        if (zzidVarZzc.zza()) {
            return zzidVarZzc;
        }
        int size = zzidVarZzc.size();
        zzid zzidVarZza = zzidVarZzc.zza(size == 0 ? 10 : size << 1);
        zzkt.zza(obj, j, zzidVarZza);
        return zzidVarZza;
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    final void zzb(Object obj, long j) {
        zzc(obj, j).i_();
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    final <E> void zza(Object obj, Object obj2, long j) {
        zzid zzidVarZzc = zzc(obj, j);
        zzid zzidVarZzc2 = zzc(obj2, j);
        int size = zzidVarZzc.size();
        int size2 = zzidVarZzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzidVarZzc.zza()) {
                zzidVarZzc = zzidVarZzc.zza(size2 + size);
            }
            zzidVarZzc.addAll(zzidVarZzc2);
        }
        if (size > 0) {
            zzidVarZzc2 = zzidVarZzc;
        }
        zzkt.zza(obj, j, zzidVarZzc2);
    }

    private static <E> zzid<E> zzc(Object obj, long j) {
        return (zzid) zzkt.zzf(obj, j);
    }
}
