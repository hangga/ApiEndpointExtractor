package com.google.firebase.auth.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
final class zzck extends zzff<Void, com.google.firebase.auth.internal.zzb> {
    public zzck() {
        super(2);
    }

    @Override // com.google.firebase.auth.api.internal.zzar
    public final String zza() {
        return "reload";
    }

    @Override // com.google.firebase.auth.api.internal.zzar
    public final TaskApiCall<zzeh, Void> zzb() {
        return TaskApiCall.builder().setAutoResolveMissingFeatures(false).setFeatures((this.zzu || this.zzv) ? null : new Feature[]{com.google.android.gms.internal.firebase_auth.zze.zza}).run(new RemoteCall(this) { // from class: com.google.firebase.auth.api.internal.zzcn
            private final zzck zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzck zzckVar = this.zza;
                zzeh zzehVar = (zzeh) obj;
                zzckVar.zzh = new zzfm(zzckVar, (TaskCompletionSource) obj2);
                if (zzckVar.zzu) {
                    zzehVar.zza().zzf(zzckVar.zze.zze(), zzckVar.zzc);
                } else {
                    zzehVar.zza().zza(new com.google.android.gms.internal.firebase_auth.zzda(zzckVar.zze.zze()), zzckVar.zzc);
                }
            }
        }).build();
    }

    @Override // com.google.firebase.auth.api.internal.zzff
    public final void zze() {
        ((com.google.firebase.auth.internal.zzb) this.zzf).zza(this.zzk, zzas.zza(this.zzd, this.zzl));
        zzb((zzck) null);
    }
}
