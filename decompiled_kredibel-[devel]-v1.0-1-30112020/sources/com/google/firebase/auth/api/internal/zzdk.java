package com.google.firebase.auth.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.AuthResult;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzdk extends zzff<AuthResult, com.google.firebase.auth.internal.zzb> {
    public zzdk() {
        super(2);
    }

    @Override // com.google.firebase.auth.api.internal.zzar
    public final String zza() {
        return "unlinkEmailCredential";
    }

    @Override // com.google.firebase.auth.api.internal.zzar
    public final TaskApiCall<zzeh, AuthResult> zzb() {
        return TaskApiCall.builder().setAutoResolveMissingFeatures(false).setFeatures((this.zzu || this.zzv) ? null : new Feature[]{com.google.android.gms.internal.firebase_auth.zze.zza}).run(new RemoteCall(this) { // from class: com.google.firebase.auth.api.internal.zzdn
            private final zzdk zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzdk zzdkVar = this.zza;
                zzeh zzehVar = (zzeh) obj;
                zzdkVar.zzh = new zzfm(zzdkVar, (TaskCompletionSource) obj2);
                if (zzdkVar.zzu) {
                    zzehVar.zza().zze(zzdkVar.zze.zze(), zzdkVar.zzc);
                } else {
                    zzehVar.zza().zza(new com.google.android.gms.internal.firebase_auth.zzec(zzdkVar.zze.zze()), zzdkVar.zzc);
                }
            }
        }).build();
    }

    @Override // com.google.firebase.auth.api.internal.zzff
    public final void zze() {
        com.google.firebase.auth.internal.zzp zzpVarZza = zzas.zza(this.zzd, this.zzl);
        ((com.google.firebase.auth.internal.zzb) this.zzf).zza(this.zzk, zzpVarZza);
        zzb((zzdk) new com.google.firebase.auth.internal.zzj(zzpVarZza));
    }
}
