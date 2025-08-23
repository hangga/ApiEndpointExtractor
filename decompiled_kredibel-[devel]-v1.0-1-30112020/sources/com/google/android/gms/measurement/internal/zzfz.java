package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.LongCompanionObject;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzfz<V> extends FutureTask<V> implements Comparable<zzfz<V>> {
    final boolean zza;
    private final long zzb;
    private final String zzc;
    private final /* synthetic */ zzfu zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfz(zzfu zzfuVar, Callable<V> callable, boolean z, String str) throws IllegalStateException {
        super(com.google.android.gms.internal.measurement.zzm.zza().zza(callable));
        this.zzd = zzfuVar;
        Preconditions.checkNotNull(str);
        this.zzb = zzfu.zzj.getAndIncrement();
        this.zzc = str;
        this.zza = z;
        if (this.zzb == LongCompanionObject.MAX_VALUE) {
            zzfuVar.zzq().zze().zza("Tasks index overflow");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfz(zzfu zzfuVar, Runnable runnable, boolean z, String str) throws IllegalStateException {
        super(com.google.android.gms.internal.measurement.zzm.zza().zza(runnable), null);
        this.zzd = zzfuVar;
        Preconditions.checkNotNull(str);
        this.zzb = zzfu.zzj.getAndIncrement();
        this.zzc = str;
        this.zza = z;
        if (this.zzb == LongCompanionObject.MAX_VALUE) {
            zzfuVar.zzq().zze().zza("Tasks index overflow");
        }
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) throws IllegalStateException {
        this.zzd.zzq().zze().zza(this.zzc, th);
        if (th instanceof zzfx) {
            Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), th);
        }
        super.setException(th);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) throws IllegalStateException {
        zzfz zzfzVar = (zzfz) obj;
        boolean z = this.zza;
        if (z != zzfzVar.zza) {
            return z ? -1 : 1;
        }
        long j = this.zzb;
        long j2 = zzfzVar.zzb;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.zzd.zzq().zzf().zza("Two tasks share the same index. index", Long.valueOf(this.zzb));
        return 0;
    }
}
