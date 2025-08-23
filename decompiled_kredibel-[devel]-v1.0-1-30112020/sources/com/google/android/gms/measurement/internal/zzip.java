package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzip implements Runnable {
    private final /* synthetic */ Bundle zza;
    private final /* synthetic */ zzin zzb;
    private final /* synthetic */ zzin zzc;
    private final /* synthetic */ long zzd;
    private final /* synthetic */ zzim zze;

    zzip(zzim zzimVar, Bundle bundle, zzin zzinVar, zzin zzinVar2, long j) {
        this.zze = zzimVar;
        this.zza = bundle;
        this.zzb = zzinVar;
        this.zzc = zzinVar2;
        this.zzd = j;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException, IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        this.zze.zza(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
