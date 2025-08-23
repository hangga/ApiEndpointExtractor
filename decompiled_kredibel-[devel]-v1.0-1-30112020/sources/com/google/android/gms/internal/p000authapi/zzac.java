package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* compiled from: com.google.android.gms:play-services-auth@@18.1.0 */
/* loaded from: classes.dex */
public final class zzac extends zzd implements zzad {
    zzac(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService");
    }

    @Override // com.google.android.gms.internal.p000authapi.zzad
    public final void zzc(zzab zzabVar, BeginSignInRequest beginSignInRequest) throws RemoteException {
        Parcel parcelZzc = zzc();
        zzf.zzc(parcelZzc, zzabVar);
        zzf.zzc(parcelZzc, beginSignInRequest);
        zzc(1, parcelZzc);
    }

    @Override // com.google.android.gms.internal.p000authapi.zzad
    public final void zzc(IStatusCallback iStatusCallback, String str) throws RemoteException {
        Parcel parcelZzc = zzc();
        zzf.zzc(parcelZzc, iStatusCallback);
        parcelZzc.writeString(str);
        zzc(2, parcelZzc);
    }
}
