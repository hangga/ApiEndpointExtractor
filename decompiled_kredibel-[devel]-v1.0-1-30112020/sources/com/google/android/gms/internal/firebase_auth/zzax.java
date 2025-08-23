package com.google.android.gms.internal.firebase_auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzax {
    private final zzaf zza;
    private final boolean zzb;
    private final zzbd zzc;
    private final int zzd;

    private zzax(zzbd zzbdVar) {
        this(zzbdVar, false, zzaj.zza, Integer.MAX_VALUE);
    }

    private zzax(zzbd zzbdVar, boolean z, zzaf zzafVar, int i) {
        this.zzc = zzbdVar;
        this.zzb = false;
        this.zza = zzafVar;
        this.zzd = Integer.MAX_VALUE;
    }

    public static zzax zza(char c) {
        zzah zzahVar = new zzah('.');
        zzav.zza(zzahVar);
        return new zzax(new zzaw(zzahVar));
    }

    public static zzax zza(String str) {
        zzao zzaoVarZzb = zzau.zzb(str);
        if (!(!zzaoVarZzb.zza("").zza())) {
            throw new IllegalArgumentException(zzbc.zza("The pattern may not match the empty string: %s", zzaoVarZzb));
        }
        return new zzax(new zzay(zzaoVarZzb));
    }

    public final List<String> zza(CharSequence charSequence) {
        zzav.zza(charSequence);
        Iterator<String> itZza = this.zzc.zza(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (itZza.hasNext()) {
            arrayList.add(itZza.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
