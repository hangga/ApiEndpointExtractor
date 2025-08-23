package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.firebase_auth.zzp;
import com.google.firebase.auth.ActionCodeUrl;
import com.google.firebase.auth.EmailAuthCredential;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzer implements com.google.firebase.auth.api.internal.zzgb<zzp.zzd> {
    private static final Logger zza = new Logger("EmailLinkSignInRequest", new String[0]);
    private final String zzb;
    private final String zzc;
    private final String zzd;

    public zzer(EmailAuthCredential emailAuthCredential, String str) {
        this.zzb = Preconditions.checkNotEmpty(emailAuthCredential.zzb());
        this.zzc = Preconditions.checkNotEmpty(emailAuthCredential.zzd());
        this.zzd = str;
    }

    @Override // com.google.firebase.auth.api.internal.zzgb
    public final /* synthetic */ zzjr zza() {
        zzp.zzd.zza zzaVarZzb = zzp.zzd.zza().zzb(this.zzb);
        ActionCodeUrl link = ActionCodeUrl.parseLink(this.zzc);
        String code = link != null ? link.getCode() : null;
        String strZza = link != null ? link.zza() : null;
        if (code != null) {
            zzaVarZzb.zza(code);
        }
        if (strZza != null) {
            zzaVarZzb.zzd(strZza);
        }
        String str = this.zzd;
        if (str != null) {
            zzaVarZzb.zzc(str);
        }
        return (zzp.zzd) ((zzig) zzaVarZzb.zzf());
    }
}
