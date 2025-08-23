package com.google.firebase.auth.api.internal;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.firebase.FirebaseExceptionMapper;
import java.util.Collections;
import java.util.concurrent.Callable;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzef implements Callable<zzan<zzew>> {
    private final zzew zza;
    private final Context zzb;

    public zzef(zzew zzewVar, Context context) {
        this.zza = zzewVar;
        this.zzb = context;
    }

    private final GoogleApi<zzew> zza(boolean z, Context context) {
        zzew zzewVar = (zzew) this.zza.clone();
        zzewVar.zza = z;
        return new zzao(context, zzeu.zza, zzewVar, new FirebaseExceptionMapper());
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ zzan<zzew> call() throws Exception {
        int remoteVersion;
        if (zzec.zza == -1 || zzec.zzb == -1) {
            int localVersion = DynamiteModule.getLocalVersion(this.zzb, "com.google.firebase.auth");
            if (localVersion == 0) {
                remoteVersion = 1;
            } else {
                int iIsGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this.zzb, 12451000);
                remoteVersion = (iIsGooglePlayServicesAvailable == 0 || iIsGooglePlayServicesAvailable == 2) ? DynamiteModule.getRemoteVersion(this.zzb, "com.google.android.gms.firebase_auth") : 0;
            }
            int unused = zzec.zza = remoteVersion;
            int unused2 = zzec.zzb = localVersion;
        }
        return new zzan<>(zzec.zza != 0 ? zza(false, this.zzb) : null, zzec.zzb != 0 ? zza(true, this.zzb) : null, new zzap(zzec.zza, zzec.zzb, Collections.emptyMap()));
    }
}
