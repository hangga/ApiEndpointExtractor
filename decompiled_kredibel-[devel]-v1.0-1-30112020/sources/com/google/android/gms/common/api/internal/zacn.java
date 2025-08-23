package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;

/* compiled from: com.google.android.gms:play-services-base@@17.1.0 */
/* loaded from: classes.dex */
final class zacn implements Runnable {
    private final /* synthetic */ zack zaky;
    private final /* synthetic */ Result zakz;

    zacn(zack zackVar, Result result) {
        this.zaky = zackVar;
        this.zakz = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                BasePendingResult.zado.set(true);
                this.zaky.zakw.sendMessage(this.zaky.zakw.obtainMessage(0, this.zaky.zakr.onSuccess(this.zakz)));
                BasePendingResult.zado.set(false);
                zack zackVar = this.zaky;
                zack.zab(this.zakz);
                GoogleApiClient googleApiClient = (GoogleApiClient) this.zaky.zadr.get();
                if (googleApiClient != null) {
                    googleApiClient.zab(this.zaky);
                }
            } catch (RuntimeException e) {
                this.zaky.zakw.sendMessage(this.zaky.zakw.obtainMessage(1, e));
                BasePendingResult.zado.set(false);
                zack zackVar2 = this.zaky;
                zack.zab(this.zakz);
                GoogleApiClient googleApiClient2 = (GoogleApiClient) this.zaky.zadr.get();
                if (googleApiClient2 != null) {
                    googleApiClient2.zab(this.zaky);
                }
            }
        } catch (Throwable th) {
            BasePendingResult.zado.set(false);
            zack zackVar3 = this.zaky;
            zack.zab(this.zakz);
            GoogleApiClient googleApiClient3 = (GoogleApiClient) this.zaky.zadr.get();
            if (googleApiClient3 != null) {
                googleApiClient3.zab(this.zaky);
            }
            throw th;
        }
    }
}
