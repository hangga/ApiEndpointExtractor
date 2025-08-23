package com.google.firebase.auth.internal;

import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.firebase_auth.zzbk;
import com.google.firebase.auth.GetTokenResult;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzap {
    private static final Logger zza = new Logger("GetTokenResultFactory", new String[0]);

    public static GetTokenResult zza(String str) {
        Map mapZza;
        try {
            mapZza = zzas.zza(str);
        } catch (com.google.firebase.auth.api.zza e) {
            zza.e("Error parsing token claims", e, new Object[0]);
            mapZza = zzbk.zza();
        }
        return new GetTokenResult(str, mapZza);
    }
}
