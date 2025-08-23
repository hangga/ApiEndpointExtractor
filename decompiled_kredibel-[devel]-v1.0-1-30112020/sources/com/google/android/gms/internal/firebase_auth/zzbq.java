package com.google.android.gms.internal.firebase_auth;

import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzbq<K, V> extends zzbj<Map.Entry<K, V>> {
    private final /* synthetic */ zzbr zza;

    zzbq(zzbr zzbrVar) {
        this.zza = zzbrVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzd;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        zzav.zza(i, this.zza.zzd);
        Object[] objArr = this.zza.zzb;
        int i2 = i * 2;
        zzbr zzbrVar = this.zza;
        Object obj = objArr[i2];
        Object[] objArr2 = zzbrVar.zzb;
        zzbr zzbrVar2 = this.zza;
        return new AbstractMap.SimpleImmutableEntry(obj, objArr2[i2 + 1]);
    }
}
