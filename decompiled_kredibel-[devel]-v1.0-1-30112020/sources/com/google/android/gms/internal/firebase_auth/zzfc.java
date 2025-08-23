package com.google.android.gms.internal.firebase_auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.internal.firebase_auth.zzp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzfc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfc> CREATOR = new zzfb();
    private List<zzfa> zza;

    public zzfc() {
        this.zza = new ArrayList();
    }

    zzfc(List<zzfa> list) {
        List<zzfa> listUnmodifiableList;
        if (list == null) {
            listUnmodifiableList = Collections.emptyList();
        } else {
            listUnmodifiableList = Collections.unmodifiableList(list);
        }
        this.zza = listUnmodifiableList;
    }

    public final List<zzfa> zza() {
        return this.zza;
    }

    public static zzfc zza(zzfc zzfcVar) {
        Preconditions.checkNotNull(zzfcVar);
        List<zzfa> list = zzfcVar.zza;
        zzfc zzfcVar2 = new zzfc();
        if (list != null && !list.isEmpty()) {
            zzfcVar2.zza.addAll(list);
        }
        return zzfcVar2;
    }

    public static zzfc zza(zzp.zzg zzgVar) {
        ArrayList arrayList = new ArrayList(zzgVar.zza());
        for (int i = 0; i < zzgVar.zza(); i++) {
            zzz zzzVarZza = zzgVar.zza(i);
            arrayList.add(new zzfa(Strings.emptyToNull(zzzVarZza.zza()), Strings.emptyToNull(zzzVarZza.zzb()), zzzVarZza.zze(), Strings.emptyToNull(zzzVarZza.zzc()), Strings.emptyToNull(zzzVarZza.zzd()), zzfl.zza(zzzVarZza.zzf()), Strings.emptyToNull(zzzVarZza.zzi()), Strings.emptyToNull(zzzVarZza.zzj()), zzzVarZza.zzh(), zzzVarZza.zzg(), false, null, zzfh.zza(zzzVarZza.zzk())));
        }
        return new zzfc(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedList(parcel, 2, this.zza, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
