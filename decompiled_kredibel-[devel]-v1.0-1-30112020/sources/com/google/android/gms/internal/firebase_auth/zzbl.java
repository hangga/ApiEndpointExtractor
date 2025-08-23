package com.google.android.gms.internal.firebase_auth;

import java.util.List;

/* JADX INFO: Add missing generic type declarations: [E] */
/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzbl<E> extends zzbj<E> {
    private final transient int zza;
    private final transient int zzb;
    private final /* synthetic */ zzbj zzc;

    zzbl(zzbj zzbjVar, int i, int i2) {
        this.zzc = zzbjVar;
        this.zza = i;
        this.zzb = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbg
    final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbg
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbg
    final int zzd() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzav.zza(i, this.zzb);
        return this.zzc.get(i + this.zza);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbj
    /* renamed from: zza */
    public final zzbj<E> subList(int i, int i2) {
        zzav.zza(i, i2, this.zzb);
        zzbj zzbjVar = this.zzc;
        int i3 = this.zza;
        return (zzbj) zzbjVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbj, java.util.List
    public final /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
