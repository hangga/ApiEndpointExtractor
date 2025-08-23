package com.google.firebase.auth.api.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.firebase_auth.zzfa;
import com.google.firebase.auth.PhoneAuthCredential;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzeo extends com.google.android.gms.internal.firebase_auth.zzb implements zzem {
    zzeo(IBinder iBinder) {
        super(iBinder, "com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, zzffVar);
        zzb(1, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar, zzfa zzfaVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, zzffVar);
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, zzfaVar);
        zzb(2, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zza(com.google.android.gms.internal.firebase_auth.zzeq zzeqVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, zzeqVar);
        zzb(3, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zza(com.google.android.gms.internal.firebase_auth.zzfq zzfqVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, zzfqVar);
        zzb(4, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zza(Status status) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, status);
        zzb(5, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void a_() throws RemoteException {
        zzb(6, zza());
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zzb() throws RemoteException {
        zzb(7, zza());
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zza(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzb(8, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zzb(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzb(9, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zza(PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, phoneAuthCredential);
        zzb(10, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zzc(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzb(11, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zza(Status status, PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, status);
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, phoneAuthCredential);
        zzb(12, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zzc() throws RemoteException {
        zzb(13, zza());
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zza(com.google.android.gms.internal.firebase_auth.zzek zzekVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, zzekVar);
        zzb(14, parcelZza);
    }

    @Override // com.google.firebase.auth.api.internal.zzem
    public final void zza(com.google.android.gms.internal.firebase_auth.zzem zzemVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.firebase_auth.zzd.zza(parcelZza, zzemVar);
        zzb(15, parcelZza);
    }
}
