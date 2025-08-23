package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
final class zzis extends zziq {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzis() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    final <L> List<L> zza(Object obj, long j) {
        return zza(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzkt.zzf(obj, j);
        if (list instanceof zzin) {
            objUnmodifiableList = ((zzin) list).h_();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzjs) && (list instanceof zzid)) {
                zzid zzidVar = (zzid) list;
                if (zzidVar.zza()) {
                    zzidVar.i_();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzkt.zza(obj, j, objUnmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <L> List<L> zza(Object obj, long j, int i) {
        zzio zzioVar;
        List<L> arrayList;
        List<L> listZzc = zzc(obj, j);
        if (listZzc.isEmpty()) {
            if (listZzc instanceof zzin) {
                arrayList = new zzio(i);
            } else if ((listZzc instanceof zzjs) && (listZzc instanceof zzid)) {
                arrayList = ((zzid) listZzc).zza(i);
            } else {
                arrayList = new ArrayList<>(i);
            }
            zzkt.zza(obj, j, arrayList);
            return arrayList;
        }
        if (zza.isAssignableFrom(listZzc.getClass())) {
            ArrayList arrayList2 = new ArrayList(listZzc.size() + i);
            arrayList2.addAll(listZzc);
            zzkt.zza(obj, j, arrayList2);
            zzioVar = arrayList2;
        } else if (listZzc instanceof zzks) {
            zzio zzioVar2 = new zzio(listZzc.size() + i);
            zzioVar2.addAll((zzks) listZzc);
            zzkt.zza(obj, j, zzioVar2);
            zzioVar = zzioVar2;
        } else {
            if (!(listZzc instanceof zzjs) || !(listZzc instanceof zzid)) {
                return listZzc;
            }
            zzid zzidVar = (zzid) listZzc;
            if (zzidVar.zza()) {
                return listZzc;
            }
            zzid zzidVarZza = zzidVar.zza(listZzc.size() + i);
            zzkt.zza(obj, j, zzidVarZza);
            return zzidVarZza;
        }
        return zzioVar;
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    final <E> void zza(Object obj, Object obj2, long j) {
        List listZzc = zzc(obj2, j);
        List listZza = zza(obj, j, listZzc.size());
        int size = listZza.size();
        int size2 = listZzc.size();
        if (size > 0 && size2 > 0) {
            listZza.addAll(listZzc);
        }
        if (size > 0) {
            listZzc = listZza;
        }
        zzkt.zza(obj, j, listZzc);
    }

    private static <E> List<E> zzc(Object obj, long j) {
        return (List) zzkt.zzf(obj, j);
    }
}
