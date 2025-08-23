package com.google.android.gms.internal.firebase_auth;

import java.util.regex.Matcher;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzap extends zzal {
    private final Matcher zza;

    zzap(Matcher matcher) {
        this.zza = (Matcher) zzav.zza(matcher);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzal
    public final boolean zza() {
        return this.zza.matches();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzal
    public final boolean zza(int i) {
        return this.zza.find(i);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzal
    public final int zzb() {
        return this.zza.end();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzal
    public final int zzc() {
        return this.zza.start();
    }
}
