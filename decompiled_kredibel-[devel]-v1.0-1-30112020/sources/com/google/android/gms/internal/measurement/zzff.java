package com.google.android.gms.internal.measurement;

import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzff<E> extends zzex<E> implements Set<E> {

    @NullableDecl
    private transient zzew<E> zza;

    static int zza(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            zzdw.zza(iMax < 1073741824, "collection too large");
            return BasicMeasure.EXACTLY;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (true) {
            double d = iHighestOneBit;
            Double.isNaN(d);
            if (d * 0.7d >= iMax) {
                return iHighestOneBit;
            }
            iHighestOneBit <<= 1;
        }
    }

    boolean zza() {
        return false;
    }

    zzff() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzff) && zza() && ((zzff) obj).zza() && hashCode() != obj.hashCode()) {
            return false;
        }
        return zzfq.zza(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzfq.zza(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    public zzew<E> zzc() {
        zzew<E> zzewVar = this.zza;
        if (zzewVar != null) {
            return zzewVar;
        }
        zzew<E> zzewVarZzh = zzh();
        this.zza = zzewVarZzh;
        return zzewVarZzh;
    }

    zzew<E> zzh() {
        return zzew.zza(toArray());
    }

    @Override // com.google.android.gms.internal.measurement.zzex, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
