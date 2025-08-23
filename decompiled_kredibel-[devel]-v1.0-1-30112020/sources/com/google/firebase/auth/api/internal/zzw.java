package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzfa;
import com.google.android.gms.internal.firebase_auth.zzfw;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzw implements zzfr<com.google.android.gms.internal.firebase_auth.zzey> {
    private final /* synthetic */ zzfr zza;
    private final /* synthetic */ com.google.android.gms.internal.firebase_auth.zzff zzb;
    private final /* synthetic */ zzx zzc;

    zzw(zzx zzxVar, zzfr zzfrVar, com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        this.zzc = zzxVar;
        this.zza = zzfrVar;
        this.zzb = zzffVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zzc.zzb.zza(com.google.firebase.auth.internal.zzy.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzey zzeyVar) {
        List<zzfa> listZzb = zzeyVar.zzb();
        if (listZzb == null || listZzb.isEmpty()) {
            this.zza.zza("No users.");
            return;
        }
        zzfa zzfaVar = listZzb.get(0);
        zzfw zzfwVar = new zzfw();
        zzfwVar.zzb(this.zzb.zzd()).zzg(this.zzc.zza);
        this.zzc.zzc.zza(this.zzc.zzb, this.zzb, zzfaVar, zzfwVar, this.zza);
    }
}
