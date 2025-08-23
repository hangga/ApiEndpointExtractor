package com.google.android.gms.internal.firebase_auth;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzbp<E> extends zzbj<E> {
    static final zzbj<Object> zza = new zzbp(new Object[0], 0);
    private final transient Object[] zzb;
    private final transient int zzc;

    zzbp(Object[] objArr, int i) {
        this.zzb = objArr;
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbg
    final int zzc() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbg
    final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbg
    final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbj, com.google.android.gms.internal.firebase_auth.zzbg
    final int zza(Object[] objArr, int i) {
        System.arraycopy(this.zzb, 0, objArr, i, this.zzc);
        return i + this.zzc;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzav.zza(i, this.zzc);
        return (E) this.zzb[i];
    }
}
