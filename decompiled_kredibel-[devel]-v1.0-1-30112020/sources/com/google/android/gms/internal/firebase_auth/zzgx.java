package com.google.android.gms.internal.firebase_auth;

import java.util.Comparator;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzgx implements Comparator<zzgv> {
    zzgx() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzgv zzgvVar, zzgv zzgvVar2) {
        zzgv zzgvVar3 = zzgvVar;
        zzgv zzgvVar4 = zzgvVar2;
        zzhe zzheVar = (zzhe) zzgvVar3.iterator();
        zzhe zzheVar2 = (zzhe) zzgvVar4.iterator();
        while (zzheVar.hasNext() && zzheVar2.hasNext()) {
            int iCompare = Integer.compare(zzgv.zzb(zzheVar.zza()), zzgv.zzb(zzheVar2.zza()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzgvVar3.zza(), zzgvVar4.zza());
    }
}
