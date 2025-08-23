package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzjr;
import java.io.InputStream;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public abstract class zzgs<MessageType extends zzjr> implements zzkb<MessageType> {
    private static final zzht zza = zzht.zza();

    private final MessageType zzb(InputStream inputStream, zzht zzhtVar) throws zzir {
        zzhh zzhmVar;
        if (inputStream == null) {
            byte[] bArr = zzii.zzb;
            zzhmVar = zzhh.zza(bArr, 0, bArr.length, false);
        } else {
            zzhmVar = new zzhm(inputStream);
        }
        MessageType messagetypeZza = zza(zzhmVar, zzhtVar);
        try {
            zzhmVar.zza(0);
            return messagetypeZza;
        } catch (zzir e) {
            throw e.zza(messagetypeZza);
        }
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkb
    public final /* synthetic */ Object zza(InputStream inputStream, zzht zzhtVar) throws zzir {
        zzla zzlaVar;
        zzjr zzjrVarZzb = zzb(inputStream, zzhtVar);
        if (zzjrVarZzb == null || zzjrVarZzb.zzaa()) {
            return zzjrVarZzb;
        }
        if (zzjrVarZzb instanceof zzgn) {
            zzlaVar = new zzla((zzgn) zzjrVarZzb);
        } else if (zzjrVarZzb instanceof zzgp) {
            zzlaVar = new zzla((zzgp) zzjrVarZzb);
        } else {
            zzlaVar = new zzla(zzjrVarZzb);
        }
        throw new zzir(zzlaVar.getMessage()).zza(zzjrVarZzb);
    }
}
