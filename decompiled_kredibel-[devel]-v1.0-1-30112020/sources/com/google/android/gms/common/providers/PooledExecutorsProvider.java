package com.google.android.gms.common.providers;

import java.util.concurrent.ScheduledExecutorService;

/* compiled from: com.google.android.gms:play-services-basement@@17.1.1 */
/* loaded from: classes.dex */
public class PooledExecutorsProvider {
    private static PooledExecutorFactory zzfm;

    /* compiled from: com.google.android.gms:play-services-basement@@17.1.1 */
    public interface PooledExecutorFactory {
        ScheduledExecutorService newSingleThreadScheduledExecutor();
    }

    public static synchronized PooledExecutorFactory getInstance() {
        if (zzfm == null) {
            zzfm = new zza();
        }
        return zzfm;
    }

    private PooledExecutorsProvider() {
    }
}
