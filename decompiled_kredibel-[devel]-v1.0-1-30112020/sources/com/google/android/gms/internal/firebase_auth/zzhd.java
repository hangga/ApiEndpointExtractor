package com.google.android.gms.internal.firebase_auth;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzhd {
    private final zzhq zza;
    private final byte[] zzb;

    private zzhd(int i) {
        this.zzb = new byte[i];
        this.zza = zzhq.zza(this.zzb);
    }

    public final zzgv zza() {
        this.zza.zzb();
        return new zzhf(this.zzb);
    }

    public final zzhq zzb() {
        return this.zza;
    }

    /* synthetic */ zzhd(int i, zzgy zzgyVar) {
        this(i);
    }
}
