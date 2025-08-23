package com.google.firebase.auth.internal;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzaz implements Executor {
    private static zzaz zza = new zzaz();
    private Handler zzb = new com.google.android.gms.internal.firebase_auth.zzj(Looper.getMainLooper());

    private zzaz() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zzb.post(runnable);
    }

    public static zzaz zza() {
        return zza;
    }
}
