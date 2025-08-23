package com.google.firebase.auth.api.internal;

import android.text.TextUtils;
import com.google.android.gms.internal.firebase_auth.zzfa;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzj implements zzfr<com.google.android.gms.internal.firebase_auth.zzey> {
    private final /* synthetic */ zzfo zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ Boolean zzd;
    private final /* synthetic */ com.google.firebase.auth.zze zze;
    private final /* synthetic */ zzee zzf;
    private final /* synthetic */ com.google.android.gms.internal.firebase_auth.zzff zzg;

    zzj(zzb zzbVar, zzfo zzfoVar, String str, String str2, Boolean bool, com.google.firebase.auth.zze zzeVar, zzee zzeeVar, com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        this.zza = zzfoVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bool;
        this.zze = zzeVar;
        this.zzf = zzeeVar;
        this.zzg = zzffVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfo
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.firebase.auth.api.internal.zzfr
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzey zzeyVar) {
        List<zzfa> listZzb = zzeyVar.zzb();
        if (listZzb == null || listZzb.isEmpty()) {
            this.zza.zza("No users.");
            return;
        }
        zzfa zzfaVar = listZzb.get(0);
        com.google.android.gms.internal.firebase_auth.zzfl zzflVarZzk = zzfaVar.zzk();
        List<com.google.android.gms.internal.firebase_auth.zzfj> listZza = zzflVarZzk != null ? zzflVarZzk.zza() : null;
        if (listZza != null && !listZza.isEmpty()) {
            if (TextUtils.isEmpty(this.zzb)) {
                listZza.get(0).zza(this.zzc);
            } else {
                int i = 0;
                while (true) {
                    if (i >= listZza.size()) {
                        break;
                    }
                    if (listZza.get(i).zzd().equals(this.zzb)) {
                        listZza.get(i).zza(this.zzc);
                        break;
                    }
                    i++;
                }
            }
        }
        Boolean bool = this.zzd;
        if (bool != null) {
            zzfaVar.zza(bool.booleanValue());
        } else {
            zzfaVar.zza(zzfaVar.zzh() - zzfaVar.zzg() < 1000);
        }
        zzfaVar.zza(this.zze);
        this.zzf.zza(this.zzg, zzfaVar);
    }
}
