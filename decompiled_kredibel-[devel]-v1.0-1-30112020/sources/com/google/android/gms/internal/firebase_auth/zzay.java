package com.google.android.gms.internal.firebase_auth;

import java.util.Iterator;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzay implements zzbd {
    private final /* synthetic */ zzao zza;

    zzay(zzao zzaoVar) {
        this.zza = zzaoVar;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzbd
    public final /* synthetic */ Iterator zza(zzax zzaxVar, CharSequence charSequence) {
        return new zzbb(this, zzaxVar, charSequence, this.zza.zza(charSequence));
    }
}
