package com.google.firebase.auth.api.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzfm<ResultT, CallbackT> implements zzfd<ResultT> {
    private final zzff<ResultT, CallbackT> zza;
    private final TaskCompletionSource<ResultT> zzb;

    public zzfm(zzff<ResultT, CallbackT> zzffVar, TaskCompletionSource<ResultT> taskCompletionSource) {
        this.zza = zzffVar;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.firebase.auth.api.internal.zzfd
    public final void zza(ResultT resultt, Status status) {
        Preconditions.checkNotNull(this.zzb, "completion source cannot be null");
        if (status != null) {
            if (this.zza.zzt != null) {
                this.zzb.setException(zzej.zza(FirebaseAuth.getInstance(this.zza.zzd), this.zza.zzt, ("reauthenticateWithCredential".equals(this.zza.zza()) || "reauthenticateWithCredentialWithData".equals(this.zza.zza())) ? this.zza.zze : null));
                return;
            } else if (this.zza.zzq != null) {
                this.zzb.setException(zzej.zza(status, this.zza.zzq, this.zza.zzr, this.zza.zzs));
                return;
            } else {
                this.zzb.setException(zzej.zza(status));
                return;
            }
        }
        this.zzb.setResult(resultt);
    }
}
