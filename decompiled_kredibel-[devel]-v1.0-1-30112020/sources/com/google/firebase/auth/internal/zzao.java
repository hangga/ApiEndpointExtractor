package com.google.firebase.auth.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzao implements Runnable {
    private final /* synthetic */ FederatedSignInActivity zza;

    zzao(FederatedSignInActivity federatedSignInActivity) {
        this.zza = federatedSignInActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza();
        FederatedSignInActivity.zza((Runnable) null);
    }
}
