package com.google.firebase.auth.api.internal;

import com.google.firebase.auth.PhoneAuthProvider;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzfi implements zzfn {
    private final /* synthetic */ String zza;

    zzfi(zzfh zzfhVar, String str) {
        this.zza = str;
    }

    @Override // com.google.firebase.auth.api.internal.zzfn
    public final void zza(PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Object... objArr) {
        onVerificationStateChangedCallbacks.onCodeAutoRetrievalTimeOut(this.zza);
    }
}
