package com.google.android.gms.internal.firebase_auth;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzbi<E> extends zzbf<E> {
    private final zzbj<E> zza;

    zzbi(zzbj<E> zzbjVar, int i) {
        super(zzbjVar.size(), i);
        this.zza = zzbjVar;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbf
    protected final E zza(int i) {
        return this.zza.get(i);
    }
}
