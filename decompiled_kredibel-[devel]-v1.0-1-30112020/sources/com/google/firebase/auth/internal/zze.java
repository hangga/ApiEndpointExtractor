package com.google.firebase.auth.internal;

import com.google.android.gms.internal.firebase_auth.zzfq;
import com.google.firebase.auth.ActionCodeInfo;
import com.google.firebase.auth.ActionCodeResult;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zze implements ActionCodeResult {
    private final int zza;
    private final String zzb;
    private final String zzc;
    private final ActionCodeInfo zzd;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public zze(zzfq zzfqVar) {
        this.zzb = zzfqVar.zzg() ? zzfqVar.zzc() : zzfqVar.zzb();
        this.zzc = zzfqVar.zzb();
        ActionCodeInfo zzcVar = null;
        if (!zzfqVar.zzh()) {
            this.zza = 3;
            this.zzd = null;
            return;
        }
        String strZzd = zzfqVar.zzd();
        char c = 65535;
        switch (strZzd.hashCode()) {
            case -1874510116:
                if (strZzd.equals("REVERT_SECOND_FACTOR_ADDITION")) {
                    c = 5;
                    break;
                }
                break;
            case -1452371317:
                if (strZzd.equals("PASSWORD_RESET")) {
                    c = 0;
                    break;
                }
                break;
            case -1341836234:
                if (strZzd.equals("VERIFY_EMAIL")) {
                    c = 1;
                    break;
                }
                break;
            case -1288726400:
                if (strZzd.equals("VERIFY_BEFORE_UPDATE_EMAIL")) {
                    c = 3;
                    break;
                }
                break;
            case 870738373:
                if (strZzd.equals("EMAIL_SIGNIN")) {
                    c = 2;
                    break;
                }
                break;
            case 970484929:
                if (strZzd.equals("RECOVER_EMAIL")) {
                    c = 4;
                    break;
                }
                break;
        }
        this.zza = c != 0 ? c != 1 ? c != 2 ? c != 3 ? c != 4 ? c != 5 ? 3 : 6 : 2 : 5 : 4 : 1 : 0;
        int i = this.zza;
        if (i == 4 || i == 3) {
            this.zzd = null;
            return;
        }
        if (zzfqVar.zzi()) {
            zzcVar = new zzf(zzfqVar.zzb(), zzar.zza(zzfqVar.zze()));
        } else if (zzfqVar.zzg()) {
            zzcVar = new zzd(zzfqVar.zzc(), zzfqVar.zzb());
        } else if (zzfqVar.zzf()) {
            zzcVar = new zzc(zzfqVar.zzb());
        }
        this.zzd = zzcVar;
    }

    @Override // com.google.firebase.auth.ActionCodeResult
    public final int getOperation() {
        return this.zza;
    }

    @Override // com.google.firebase.auth.ActionCodeResult
    public final ActionCodeInfo getInfo() {
        return this.zzd;
    }

    @Override // com.google.firebase.auth.ActionCodeResult
    public final String getData(int i) {
        if (this.zza == 4) {
            return null;
        }
        if (i == 0) {
            return this.zzb;
        }
        if (i != 1) {
            return null;
        }
        return this.zzc;
    }
}
