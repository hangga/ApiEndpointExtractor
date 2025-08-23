package com.google.android.gms.internal.firebase_auth;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzbb extends zzba {
    private final /* synthetic */ zzal zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbb(zzay zzayVar, zzax zzaxVar, CharSequence charSequence, zzal zzalVar) {
        super(zzaxVar, charSequence);
        this.zzb = zzalVar;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzba
    public final int zza(int i) {
        if (this.zzb.zza(i)) {
            return this.zzb.zzc();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzba
    public final int zzb(int i) {
        return this.zzb.zzb();
    }
}
