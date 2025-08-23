package com.google.android.gms.internal.firebase_auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzgg extends AbstractSafeParcelable implements com.google.firebase.auth.api.internal.zzen<zzgg, zzp.zzu> {
    public static final Parcelable.Creator<zzgg> CREATOR = new zzgf();
    private String zza;
    private String zzb;
    private long zzc;
    private boolean zzd;

    public zzgg() {
    }

    zzgg(String str, String str2, long j, boolean z) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j;
        this.zzd = z;
    }

    public final String zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final long zzd() {
        return this.zzc;
    }

    public final boolean zze() {
        return this.zzd;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeLong(parcel, 4, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zzd);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.firebase.auth.api.internal.zzen
    public final zzkb<zzp.zzu> zza() {
        return zzp.zzu.zze();
    }

    @Override // com.google.firebase.auth.api.internal.zzen
    public final /* synthetic */ com.google.firebase.auth.api.internal.zzen zza(zzjr zzjrVar) {
        if (!(zzjrVar instanceof zzp.zzu)) {
            throw new IllegalArgumentException("The passed proto must be an instance of VerifyCustomTokenResponse.");
        }
        zzp.zzu zzuVar = (zzp.zzu) zzjrVar;
        this.zza = Strings.emptyToNull(zzuVar.zza());
        this.zzb = Strings.emptyToNull(zzuVar.zzb());
        this.zzc = zzuVar.zzc();
        this.zzd = zzuVar.zzd();
        return this;
    }
}
