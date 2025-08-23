package com.google.android.gms.internal.firebase_auth;

import java.io.IOException;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzjj<K, V> {
    static <K, V> void zza(zzhq zzhqVar, zzji<K, V> zzjiVar, K k, V v) throws IOException {
        zzhz.zza(zzhqVar, zzjiVar.zza, 1, k);
        zzhz.zza(zzhqVar, zzjiVar.zzc, 2, v);
    }

    static <K, V> int zza(zzji<K, V> zzjiVar, K k, V v) {
        return zzhz.zza(zzjiVar.zza, 1, k) + zzhz.zza(zzjiVar.zzc, 2, v);
    }
}
