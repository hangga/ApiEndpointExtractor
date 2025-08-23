package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.firebase.auth.AdditionalUserInfo;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzj implements AuthResult {
    public static final Parcelable.Creator<zzj> CREATOR = new zzi();
    private zzp zza;
    private zzh zzb;
    private com.google.firebase.auth.zze zzc;

    zzj(zzp zzpVar, zzh zzhVar, com.google.firebase.auth.zze zzeVar) {
        this.zza = zzpVar;
        this.zzb = zzhVar;
        this.zzc = zzeVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public zzj(zzp zzpVar) {
        this.zza = (zzp) Preconditions.checkNotNull(zzpVar);
        List<zzl> listZzg = this.zza.zzg();
        this.zzb = null;
        for (int i = 0; i < listZzg.size(); i++) {
            if (!TextUtils.isEmpty(listZzg.get(i).zza())) {
                this.zzb = new zzh(listZzg.get(i).getProviderId(), listZzg.get(i).zza(), zzpVar.zzh());
            }
        }
        if (this.zzb == null) {
            this.zzb = new zzh(zzpVar.zzh());
        }
        this.zzc = zzpVar.zzi();
    }

    @Override // com.google.firebase.auth.AuthResult
    public final FirebaseUser getUser() {
        return this.zza;
    }

    @Override // com.google.firebase.auth.AuthResult
    public final AdditionalUserInfo getAdditionalUserInfo() {
        return this.zzb;
    }

    @Override // com.google.firebase.auth.AuthResult
    public final AuthCredential getCredential() {
        return this.zzc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, getUser(), i, false);
        SafeParcelWriter.writeParcelable(parcel, 2, getAdditionalUserInfo(), i, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
