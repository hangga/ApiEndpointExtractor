package com.google.android.gms.internal.firebase_auth;

import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public abstract class zzbm<E> extends zzbg<E> implements Set<E> {

    @NullableDecl
    private transient zzbj<E> zza;

    zzbm() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        return zzbv.zza(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzbv.zza(this);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbg
    public zzbj<E> zze() {
        zzbj<E> zzbjVar = this.zza;
        if (zzbjVar != null) {
            return zzbjVar;
        }
        zzbj<E> zzbjVarZzf = zzf();
        this.zza = zzbjVarZzf;
        return zzbjVarZzf;
    }

    zzbj<E> zzf() {
        return zzbj.zza(toArray());
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
