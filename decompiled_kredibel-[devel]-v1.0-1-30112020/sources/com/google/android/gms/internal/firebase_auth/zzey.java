package com.google.android.gms.internal.firebase_auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.internal.firebase_auth.zzp;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzey extends AbstractSafeParcelable implements com.google.firebase.auth.api.internal.zzen<zzey, zzp.zzg> {
    public static final Parcelable.Creator<zzey> CREATOR = new zzex();
    private zzfc zza;

    public zzey() {
    }

    zzey(zzfc zzfcVar) {
        this.zza = zzfcVar == null ? new zzfc() : zzfc.zza(zzfcVar);
    }

    public final List<zzfa> zzb() {
        return this.zza.zza();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zza, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.firebase.auth.api.internal.zzen
    public final zzkb<zzp.zzg> zza() {
        return zzp.zzg.zzb();
    }

    @Override // com.google.firebase.auth.api.internal.zzen
    public final /* synthetic */ com.google.firebase.auth.api.internal.zzen zza(zzjr zzjrVar) {
        if (!(zzjrVar instanceof zzp.zzg)) {
            throw new IllegalArgumentException("The passed proto must be an instance of GetAccountInfoResponse.");
        }
        zzp.zzg zzgVar = (zzp.zzg) zzjrVar;
        if (zzgVar.zza() == 0) {
            this.zza = new zzfc();
        } else {
            this.zza = zzfc.zza(zzgVar);
        }
        return this;
    }
}
