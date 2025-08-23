package com.google.android.gms.internal.firebase_auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzjd extends zzjb {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzjd() {
        super();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjb
    final <L> List<L> zza(Object obj, long j) {
        return zza(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjb
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzlf.zzf(obj, j);
        if (list instanceof zziy) {
            objUnmodifiableList = ((zziy) list).b_();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzka) && (list instanceof zzio)) {
                zzio zzioVar = (zzio) list;
                if (zzioVar.zza()) {
                    zzioVar.c_();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzlf.zza(obj, j, objUnmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <L> List<L> zza(Object obj, long j, int i) {
        zziz zzizVar;
        List<L> arrayList;
        List<L> listZzc = zzc(obj, j);
        if (listZzc.isEmpty()) {
            if (listZzc instanceof zziy) {
                arrayList = new zziz(i);
            } else if ((listZzc instanceof zzka) && (listZzc instanceof zzio)) {
                arrayList = ((zzio) listZzc).zza(i);
            } else {
                arrayList = new ArrayList<>(i);
            }
            zzlf.zza(obj, j, arrayList);
            return arrayList;
        }
        if (zza.isAssignableFrom(listZzc.getClass())) {
            ArrayList arrayList2 = new ArrayList(listZzc.size() + i);
            arrayList2.addAll(listZzc);
            zzlf.zza(obj, j, arrayList2);
            zzizVar = arrayList2;
        } else if (listZzc instanceof zzle) {
            zziz zzizVar2 = new zziz(listZzc.size() + i);
            zzizVar2.addAll((zzle) listZzc);
            zzlf.zza(obj, j, zzizVar2);
            zzizVar = zzizVar2;
        } else {
            if (!(listZzc instanceof zzka) || !(listZzc instanceof zzio)) {
                return listZzc;
            }
            zzio zzioVar = (zzio) listZzc;
            if (zzioVar.zza()) {
                return listZzc;
            }
            zzio zzioVarZza = zzioVar.zza(listZzc.size() + i);
            zzlf.zza(obj, j, zzioVarZza);
            return zzioVarZza;
        }
        return zzizVar;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjb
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
        zzlf.zza(obj, j, listZzc);
    }

    private static <E> List<E> zzc(Object obj, long j) {
        return (List) zzlf.zzf(obj, j);
    }
}
