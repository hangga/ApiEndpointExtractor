package com.google.firebase.auth.api.internal;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzfa;
import com.google.android.gms.internal.firebase_auth.zzgm;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.ActionCodeResult;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.FirebaseAuthProvider;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.auth.PhoneMultiFactorAssertion;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.SignInMethodQueryResult;
import com.google.firebase.auth.UserProfileChangeRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzas extends zzak<zzew> {
    private final Context zza;
    private final zzew zzb;
    private final Future<zzan<zzew>> zzc = zza();

    zzas(Context context, zzew zzewVar) {
        this.zza = context;
        this.zzb = zzewVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzak
    final Future<zzan<zzew>> zza() {
        Future<zzan<zzew>> future = this.zzc;
        if (future != null) {
            return future;
        }
        return com.google.android.gms.internal.firebase_auth.zzf.zza().zza(com.google.android.gms.internal.firebase_auth.zzk.zzb).submit(new zzef(this.zzb, this.zza));
    }

    public final Task<GetTokenResult> zza(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzbk zzbkVar = (zzbk) new zzbk(str).zza(firebaseApp).zza(firebaseUser).zza((zzff<GetTokenResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zza(zzbkVar), (zzar) zzbkVar);
    }

    public final Task<AuthResult> zza(FirebaseApp firebaseApp, String str, String str2, com.google.firebase.auth.internal.zzb zzbVar) {
        zzcw zzcwVar = (zzcw) new zzcw(str, str2).zza(firebaseApp).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbVar);
        return zza((Task) zzb(zzcwVar), (zzar) zzcwVar);
    }

    public final Task<AuthResult> zza(FirebaseApp firebaseApp, AuthCredential authCredential, String str, com.google.firebase.auth.internal.zzb zzbVar) {
        zzcu zzcuVar = (zzcu) new zzcu(authCredential, str).zza(firebaseApp).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbVar);
        return zza((Task) zzb(zzcuVar), (zzar) zzcuVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, FirebaseUser firebaseUser, AuthCredential authCredential, String str, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzbu zzbuVar = (zzbu) new zzbu(authCredential, str).zza(firebaseApp).zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzbuVar), (zzar) zzbuVar);
    }

    public final Task<AuthResult> zzb(FirebaseApp firebaseApp, FirebaseUser firebaseUser, AuthCredential authCredential, String str, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzbw zzbwVar = (zzbw) new zzbw(authCredential, str).zza(firebaseApp).zza(firebaseUser).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzbwVar), (zzar) zzbwVar);
    }

    public final Task<AuthResult> zza(FirebaseApp firebaseApp, com.google.firebase.auth.internal.zzb zzbVar, String str) {
        zzcs zzcsVar = (zzcs) new zzcs(str).zza(firebaseApp).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbVar);
        return zza((Task) zzb(zzcsVar), (zzar) zzcsVar);
    }

    public final void zza(FirebaseApp firebaseApp, com.google.android.gms.internal.firebase_auth.zzfr zzfrVar, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Activity activity, Executor executor) {
        zzea zzeaVar = (zzea) new zzea(zzfrVar).zza(firebaseApp).zza(onVerificationStateChangedCallbacks, activity, executor);
        zza((Task) zzb(zzeaVar), (zzar) zzeaVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, FirebaseUser firebaseUser, UserProfileChangeRequest userProfileChangeRequest, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzdu zzduVar = (zzdu) new zzdu(userProfileChangeRequest).zza(firebaseApp).zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzduVar), (zzar) zzduVar);
    }

    public final Task<Void> zzb(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzdo zzdoVar = (zzdo) new zzdo(str).zza(firebaseApp).zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzdoVar), (zzar) zzdoVar);
    }

    public final Task<Void> zzc(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzdq zzdqVar = (zzdq) new zzdq(str).zza(firebaseApp).zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzdqVar), (zzar) zzdqVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzds zzdsVar = (zzds) new zzds(phoneAuthCredential).zza(firebaseApp).zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzdsVar), (zzar) zzdsVar);
    }

    public final Task<AuthResult> zza(FirebaseApp firebaseApp, String str, String str2, String str3, com.google.firebase.auth.internal.zzb zzbVar) {
        zzba zzbaVar = (zzba) new zzba(str, str2, str3).zza(firebaseApp).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbVar);
        return zza((Task) zzb(zzbaVar), (zzar) zzbaVar);
    }

    public final Task<AuthResult> zzb(FirebaseApp firebaseApp, String str, String str2, String str3, com.google.firebase.auth.internal.zzb zzbVar) {
        zzcy zzcyVar = (zzcy) new zzcy(str, str2, str3).zza(firebaseApp).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbVar);
        return zza((Task) zzb(zzcyVar), (zzar) zzcyVar);
    }

    public final Task<AuthResult> zza(FirebaseApp firebaseApp, EmailAuthCredential emailAuthCredential, com.google.firebase.auth.internal.zzb zzbVar) {
        zzda zzdaVar = (zzda) new zzda(emailAuthCredential).zza(firebaseApp).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbVar);
        return zza((Task) zzb(zzdaVar), (zzar) zzdaVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, String str2, String str3, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzcc zzccVar = (zzcc) new zzcc(str, str2, str3).zza(firebaseApp).zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzccVar), (zzar) zzccVar);
    }

    public final Task<AuthResult> zzb(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, String str2, String str3, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzce zzceVar = (zzce) new zzce(str, str2, str3).zza(firebaseApp).zza(firebaseUser).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzceVar), (zzar) zzceVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzby zzbyVar = (zzby) new zzby(emailAuthCredential).zza(firebaseApp).zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzbyVar), (zzar) zzbyVar);
    }

    public final Task<AuthResult> zzb(FirebaseApp firebaseApp, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzca zzcaVar = (zzca) new zzca(emailAuthCredential).zza(firebaseApp).zza(firebaseUser).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzcaVar), (zzar) zzcaVar);
    }

    public final Task<AuthResult> zza(FirebaseApp firebaseApp, PhoneAuthCredential phoneAuthCredential, String str, com.google.firebase.auth.internal.zzb zzbVar) {
        zzdc zzdcVar = (zzdc) new zzdc(phoneAuthCredential, str).zza(firebaseApp).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbVar);
        return zza((Task) zzb(zzdcVar), (zzar) zzdcVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, String str, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzcg zzcgVar = (zzcg) new zzcg(phoneAuthCredential, str).zza(firebaseApp).zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzcgVar), (zzar) zzcgVar);
    }

    public final Task<AuthResult> zzb(FirebaseApp firebaseApp, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, String str, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzci zzciVar = (zzci) new zzci(phoneAuthCredential, str).zza(firebaseApp).zza(firebaseUser).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzciVar), (zzar) zzciVar);
    }

    public final Task<SignInMethodQueryResult> zza(FirebaseApp firebaseApp, String str, String str2) {
        zzbe zzbeVar = (zzbe) new zzbe(str, str2).zza(firebaseApp);
        return zza((Task) zza(zzbeVar), (zzar) zzbeVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, String str, ActionCodeSettings actionCodeSettings, String str2) {
        actionCodeSettings.zza(zzgm.PASSWORD_RESET);
        zzco zzcoVar = (zzco) new zzco(str, actionCodeSettings, str2, "sendPasswordResetEmail").zza(firebaseApp);
        return zza((Task) zzb(zzcoVar), (zzar) zzcoVar);
    }

    public final Task<Void> zzb(FirebaseApp firebaseApp, String str, ActionCodeSettings actionCodeSettings, String str2) {
        actionCodeSettings.zza(zzgm.EMAIL_SIGNIN);
        zzco zzcoVar = (zzco) new zzco(str, actionCodeSettings, str2, "sendSignInLinkToEmail").zza(firebaseApp);
        return zza((Task) zzb(zzcoVar), (zzar) zzcoVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, ActionCodeSettings actionCodeSettings, String str) {
        zzcm zzcmVar = (zzcm) new zzcm(str, actionCodeSettings).zza(firebaseApp);
        return zza((Task) zzb(zzcmVar), (zzar) zzcmVar);
    }

    public final Task<ActionCodeResult> zzb(FirebaseApp firebaseApp, String str, String str2) {
        zzaw zzawVar = (zzaw) new zzaw(str, str2).zza(firebaseApp);
        return zza((Task) zzb(zzawVar), (zzar) zzawVar);
    }

    public final Task<Void> zzc(FirebaseApp firebaseApp, String str, String str2) {
        zzau zzauVar = (zzau) new zzau(str, str2).zza(firebaseApp);
        return zza((Task) zzb(zzauVar), (zzar) zzauVar);
    }

    public final Task<String> zzd(FirebaseApp firebaseApp, String str, String str2) {
        zzdy zzdyVar = (zzdy) new zzdy(str, str2).zza(firebaseApp);
        return zza((Task) zzb(zzdyVar), (zzar) zzdyVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, String str, String str2, String str3) {
        zzay zzayVar = (zzay) new zzay(str, str2, str3).zza(firebaseApp);
        return zza((Task) zzb(zzayVar), (zzar) zzayVar);
    }

    public final Task<AuthResult> zza(FirebaseApp firebaseApp, FirebaseUser firebaseUser, AuthCredential authCredential, com.google.firebase.auth.internal.zzbc zzbcVar) {
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzbcVar);
        List<String> listZza = firebaseUser.zza();
        if (listZza != null && listZza.contains(authCredential.getProvider())) {
            return Tasks.forException(zzej.zza(new Status(FirebaseError.ERROR_PROVIDER_ALREADY_LINKED)));
        }
        if (authCredential instanceof EmailAuthCredential) {
            EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredential;
            if (!emailAuthCredential.zzg()) {
                zzbm zzbmVar = (zzbm) new zzbm(emailAuthCredential).zza(firebaseApp).zza(firebaseUser).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
                return zza((Task) zzb(zzbmVar), (zzar) zzbmVar);
            }
            zzbs zzbsVar = (zzbs) new zzbs(emailAuthCredential).zza(firebaseApp).zza(firebaseUser).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
            return zza((Task) zzb(zzbsVar), (zzar) zzbsVar);
        }
        if (authCredential instanceof PhoneAuthCredential) {
            zzbq zzbqVar = (zzbq) new zzbq((PhoneAuthCredential) authCredential).zza(firebaseApp).zza(firebaseUser).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
            return zza((Task) zzb(zzbqVar), (zzar) zzbqVar);
        }
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzbcVar);
        zzbo zzboVar = (zzbo) new zzbo(authCredential).zza(firebaseApp).zza(firebaseUser).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzboVar), (zzar) zzboVar);
    }

    public final Task<AuthResult> zzd(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, com.google.firebase.auth.internal.zzbc zzbcVar) {
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzbcVar);
        List<String> listZza = firebaseUser.zza();
        if ((listZza != null && !listZza.contains(str)) || firebaseUser.isAnonymous()) {
            return Tasks.forException(zzej.zza(new Status(FirebaseError.ERROR_NO_SUCH_PROVIDER, str)));
        }
        char c = 65535;
        if (str.hashCode() == 1216985755 && str.equals("password")) {
            c = 0;
        }
        if (c == 0) {
            zzdk zzdkVar = (zzdk) new zzdk().zza(firebaseApp).zza(firebaseUser).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
            return zza((Task) zzb(zzdkVar), (zzar) zzdkVar);
        }
        zzdm zzdmVar = (zzdm) new zzdm(str).zza(firebaseApp).zza(firebaseUser).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zzb(zzdmVar), (zzar) zzdmVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, FirebaseUser firebaseUser, com.google.firebase.auth.internal.zzbc zzbcVar) {
        zzck zzckVar = (zzck) new zzck().zza(firebaseApp).zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar);
        return zza((Task) zza(zzckVar), (zzar) zzckVar);
    }

    public final Task<Void> zza(FirebaseUser firebaseUser, com.google.firebase.auth.internal.zzaf zzafVar) {
        zzbc zzbcVar = (zzbc) new zzbc().zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzaf>) zzafVar).zza((com.google.firebase.auth.internal.zzae) zzafVar);
        return zza((Task) zzb(zzbcVar), (zzar) zzbcVar);
    }

    public final Task<Void> zza(String str) {
        zzcq zzcqVar = new zzcq(str);
        return zza((Task) zzb(zzcqVar), (zzar) zzcqVar);
    }

    public final Task<Void> zza(com.google.firebase.auth.internal.zzw zzwVar, String str, String str2, long j, boolean z, boolean z2, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Executor executor, Activity activity) {
        zzde zzdeVar = new zzde(zzwVar, str, str2, j, z, z2);
        zzdeVar.zza(onVerificationStateChangedCallbacks, activity, executor);
        return zzb(zzdeVar);
    }

    public final Task<Void> zza(FirebaseApp firebaseApp, PhoneMultiFactorAssertion phoneMultiFactorAssertion, FirebaseUser firebaseUser, String str, com.google.firebase.auth.internal.zzb zzbVar) {
        zzbg zzbgVar = new zzbg(phoneMultiFactorAssertion, firebaseUser.zze(), str);
        zzbgVar.zza(firebaseApp).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbVar);
        return zzb(zzbgVar);
    }

    public final Task<Void> zza(com.google.firebase.auth.internal.zzw zzwVar, PhoneMultiFactorInfo phoneMultiFactorInfo, String str, long j, boolean z, boolean z2, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Executor executor, Activity activity) {
        zzdg zzdgVar = new zzdg(phoneMultiFactorInfo, zzwVar.zzb(), str, j, z, z2);
        zzdgVar.zza(onVerificationStateChangedCallbacks, activity, executor);
        return zzb(zzdgVar);
    }

    public final Task<AuthResult> zza(FirebaseApp firebaseApp, FirebaseUser firebaseUser, PhoneMultiFactorAssertion phoneMultiFactorAssertion, String str, com.google.firebase.auth.internal.zzb zzbVar) {
        zzbi zzbiVar = new zzbi(phoneMultiFactorAssertion, str);
        zzbiVar.zza(firebaseApp).zza((zzff<AuthResult, com.google.firebase.auth.internal.zzb>) zzbVar);
        if (firebaseUser != null) {
            zzbiVar.zza(firebaseUser);
        }
        return zzb(zzbiVar);
    }

    public final Task<Void> zze(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, com.google.firebase.auth.internal.zzbc zzbcVar) {
        return zzb((zzdi) new zzdi(firebaseUser.zze(), str).zza(firebaseApp).zza(firebaseUser).zza((zzff<Void, com.google.firebase.auth.internal.zzb>) zzbcVar).zza((com.google.firebase.auth.internal.zzae) zzbcVar));
    }

    public final Task<Void> zza(String str, String str2, ActionCodeSettings actionCodeSettings) {
        actionCodeSettings.zza(zzgm.VERIFY_AND_CHANGE_EMAIL);
        return zzb(new zzdw(str, str2, actionCodeSettings));
    }

    static com.google.firebase.auth.internal.zzp zza(FirebaseApp firebaseApp, zzfa zzfaVar) {
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotNull(zzfaVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.google.firebase.auth.internal.zzl(zzfaVar, FirebaseAuthProvider.PROVIDER_ID));
        List<com.google.android.gms.internal.firebase_auth.zzfj> listZzj = zzfaVar.zzj();
        if (listZzj != null && !listZzj.isEmpty()) {
            for (int i = 0; i < listZzj.size(); i++) {
                arrayList.add(new com.google.firebase.auth.internal.zzl(listZzj.get(i)));
            }
        }
        com.google.firebase.auth.internal.zzp zzpVar = new com.google.firebase.auth.internal.zzp(firebaseApp, arrayList);
        zzpVar.zza(new com.google.firebase.auth.internal.zzr(zzfaVar.zzh(), zzfaVar.zzg()));
        zzpVar.zza(zzfaVar.zzi());
        zzpVar.zza(zzfaVar.zzl());
        zzpVar.zzb(com.google.firebase.auth.internal.zzar.zza(zzfaVar.zzm()));
        return zzpVar;
    }

    private final <ResultT> Task<ResultT> zza(Task<ResultT> task, zzar<zzeh, ResultT> zzarVar) {
        return (Task<ResultT>) task.continueWithTask(new zzav(this, zzarVar));
    }
}
