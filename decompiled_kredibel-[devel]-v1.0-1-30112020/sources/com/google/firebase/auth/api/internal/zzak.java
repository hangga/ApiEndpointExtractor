package com.google.firebase.auth.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.api.internal.zzam;
import java.util.concurrent.Future;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public abstract class zzak<T extends zzam> {
    private static Logger zza = new Logger("BiChannelGoogleApi", "FirebaseAuth: ");
    private zzan<T> zzb;

    abstract Future<zzan<T>> zza();

    public final <ResultT, A extends Api.AnyClient> Task<ResultT> zza(zzar<A, ResultT> zzarVar) {
        GoogleApi<T> googleApiZza = zza(zzarVar.zza());
        if (googleApiZza == null) {
            return zzb();
        }
        if (((zzam) googleApiZza.getApiOptions()).zza) {
            zzarVar.zzd();
        }
        return (Task<ResultT>) googleApiZza.doRead(zzarVar.zzb());
    }

    public final <ResultT, A extends Api.AnyClient> Task<ResultT> zzb(zzar<A, ResultT> zzarVar) {
        GoogleApi<T> googleApiZza = zza(zzarVar.zza());
        if (googleApiZza == null) {
            return zzb();
        }
        if (((zzam) googleApiZza.getApiOptions()).zza) {
            zzarVar.zzd();
        }
        return (Task<ResultT>) googleApiZza.doWrite(zzarVar.zzb());
    }

    private static <ResultT> Task<ResultT> zzb() {
        return Tasks.forException(zzej.zza(new Status(FirebaseError.ERROR_INTERNAL_ERROR, "Unable to connect to GoogleApi instance - Google Play Services may be unavailable")));
    }

    private final GoogleApi<T> zza(String str) {
        zzan<T> zzanVarZzc = zzc();
        if (zzanVarZzc.zzc.zza(str)) {
            Logger logger = zza;
            String strValueOf = String.valueOf(zzanVarZzc.zzb);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 43);
            sb.append("getGoogleApiForMethod() returned Fallback: ");
            sb.append(strValueOf);
            logger.i(sb.toString(), new Object[0]);
            return (GoogleApi<T>) zzanVarZzc.zzb;
        }
        Logger logger2 = zza;
        String strValueOf2 = String.valueOf(zzanVarZzc.zza);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 38);
        sb2.append("getGoogleApiForMethod() returned Gms: ");
        sb2.append(strValueOf2);
        logger2.i(sb2.toString(), new Object[0]);
        return (GoogleApi<T>) zzanVarZzc.zza;
    }

    private final zzan<T> zzc() {
        zzan<T> zzanVar;
        synchronized (this) {
            if (this.zzb == null) {
                try {
                    this.zzb = zza().get();
                } catch (Exception e) {
                    String strValueOf = String.valueOf(e.getMessage());
                    throw new RuntimeException(strValueOf.length() != 0 ? "There was an error while initializing the connection to Google Play Services: ".concat(strValueOf) : new String("There was an error while initializing the connection to Google Play Services: "));
                }
            }
            zzanVar = this.zzb;
        }
        return zzanVar;
    }
}
