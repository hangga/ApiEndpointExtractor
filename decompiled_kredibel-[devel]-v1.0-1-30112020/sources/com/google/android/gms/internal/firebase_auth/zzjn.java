package com.google.android.gms.internal.firebase_auth;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzjn implements zzjk {
    zzjn() {
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjk
    public final Map<?, ?> zza(Object obj) {
        return (zzjl) obj;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjk
    public final zzji<?, ?> zzf(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjk
    public final Map<?, ?> zzb(Object obj) {
        return (zzjl) obj;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjk
    public final boolean zzc(Object obj) {
        return !((zzjl) obj).zzd();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjk
    public final Object zzd(Object obj) {
        ((zzjl) obj).zzc();
        return obj;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjk
    public final Object zze(Object obj) {
        return zzjl.zza().zzb();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjk
    public final Object zza(Object obj, Object obj2) {
        zzjl zzjlVarZzb = (zzjl) obj;
        zzjl zzjlVar = (zzjl) obj2;
        if (!zzjlVar.isEmpty()) {
            if (!zzjlVarZzb.zzd()) {
                zzjlVarZzb = zzjlVarZzb.zzb();
            }
            zzjlVarZzb.zza(zzjlVar);
        }
        return zzjlVarZzb;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjk
    public final int zza(int i, Object obj, Object obj2) {
        zzjl zzjlVar = (zzjl) obj;
        if (zzjlVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzjlVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }
}
