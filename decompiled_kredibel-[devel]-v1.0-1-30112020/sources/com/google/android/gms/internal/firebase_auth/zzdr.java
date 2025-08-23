package com.google.android.gms.internal.firebase_auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.auth.EmailAuthCredential;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzdr implements Parcelable.Creator<zzds> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzds[] newArray(int i) {
        return new zzds[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzds createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        EmailAuthCredential emailAuthCredential = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            if (SafeParcelReader.getFieldId(header) == 1) {
                emailAuthCredential = (EmailAuthCredential) SafeParcelReader.createParcelable(parcel, header, EmailAuthCredential.CREATOR);
            } else {
                SafeParcelReader.skipUnknownField(parcel, header);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new zzds(emailAuthCredential);
    }
}
