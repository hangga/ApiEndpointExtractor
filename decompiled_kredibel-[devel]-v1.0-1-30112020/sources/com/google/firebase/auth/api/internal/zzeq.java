package com.google.firebase.auth.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.firebase_auth.zzei;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.UserProfileChangeRequest;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public abstract class zzeq extends com.google.android.gms.internal.firebase_auth.zza implements zzer {
    public zzeq() {
        super("com.google.firebase.auth.api.internal.IFirebaseAuthService");
    }

    @Override // com.google.android.gms.internal.firebase_auth.zza
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzem zzeoVar = null;
        switch (i) {
            case 1:
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface;
                    } else {
                        zzeoVar = new zzeo(strongBinder);
                    }
                }
                zza(string, zzeoVar);
                break;
            case 2:
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface2 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface2;
                    } else {
                        zzeoVar = new zzeo(strongBinder2);
                    }
                }
                zzb(string2, zzeoVar);
                break;
            case 3:
                com.google.android.gms.internal.firebase_auth.zzgc zzgcVar = (com.google.android.gms.internal.firebase_auth.zzgc) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzgc.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface3 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface3;
                    } else {
                        zzeoVar = new zzeo(strongBinder3);
                    }
                }
                zza(zzgcVar, zzeoVar);
                break;
            case 4:
                String string3 = parcel.readString();
                UserProfileChangeRequest userProfileChangeRequest = (UserProfileChangeRequest) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, UserProfileChangeRequest.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface4 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface4;
                    } else {
                        zzeoVar = new zzeo(strongBinder4);
                    }
                }
                zza(string3, userProfileChangeRequest, zzeoVar);
                break;
            case 5:
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface5 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface5;
                    } else {
                        zzeoVar = new zzeo(strongBinder5);
                    }
                }
                zza(string4, string5, zzeoVar);
                break;
            case 6:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface6 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface6;
                    } else {
                        zzeoVar = new zzeo(strongBinder6);
                    }
                }
                zzb(string6, string7, zzeoVar);
                break;
            case 7:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface7 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface7;
                    } else {
                        zzeoVar = new zzeo(strongBinder7);
                    }
                }
                zzc(string8, string9, zzeoVar);
                break;
            case 8:
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface8 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface8;
                    } else {
                        zzeoVar = new zzeo(strongBinder8);
                    }
                }
                zzd(string10, string11, zzeoVar);
                break;
            case 9:
                String string12 = parcel.readString();
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface9 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface9;
                    } else {
                        zzeoVar = new zzeo(strongBinder9);
                    }
                }
                zzc(string12, zzeoVar);
                break;
            case 10:
                String string13 = parcel.readString();
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface10 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface10;
                    } else {
                        zzeoVar = new zzeo(strongBinder10);
                    }
                }
                zzd(string13, zzeoVar);
                break;
            case 11:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface11 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface11;
                    } else {
                        zzeoVar = new zzeo(strongBinder11);
                    }
                }
                zza(string14, string15, string16, zzeoVar);
                break;
            case 12:
                String string17 = parcel.readString();
                com.google.android.gms.internal.firebase_auth.zzgc zzgcVar2 = (com.google.android.gms.internal.firebase_auth.zzgc) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzgc.CREATOR);
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface12 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface12;
                    } else {
                        zzeoVar = new zzeo(strongBinder12);
                    }
                }
                zza(string17, zzgcVar2, zzeoVar);
                break;
            case 13:
                String string18 = parcel.readString();
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface13 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface13;
                    } else {
                        zzeoVar = new zzeo(strongBinder13);
                    }
                }
                zze(string18, zzeoVar);
                break;
            case 14:
                String string19 = parcel.readString();
                String string20 = parcel.readString();
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface14 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface14;
                    } else {
                        zzeoVar = new zzeo(strongBinder14);
                    }
                }
                zze(string19, string20, zzeoVar);
                break;
            case 15:
                String string21 = parcel.readString();
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface15 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface15;
                    } else {
                        zzeoVar = new zzeo(strongBinder15);
                    }
                }
                zzf(string21, zzeoVar);
                break;
            case 16:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface16 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface16;
                    } else {
                        zzeoVar = new zzeo(strongBinder16);
                    }
                }
                zza(zzeoVar);
                break;
            case 17:
                String string22 = parcel.readString();
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface17 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface17;
                    } else {
                        zzeoVar = new zzeo(strongBinder17);
                    }
                }
                zzg(string22, zzeoVar);
                break;
            case 18:
                String string23 = parcel.readString();
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface18 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface18;
                    } else {
                        zzeoVar = new zzeo(strongBinder18);
                    }
                }
                zzh(string23, zzeoVar);
                break;
            case 19:
                String string24 = parcel.readString();
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface19 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface19;
                    } else {
                        zzeoVar = new zzeo(strongBinder19);
                    }
                }
                zzi(string24, zzeoVar);
                break;
            case 20:
                String string25 = parcel.readString();
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface20 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface20;
                    } else {
                        zzeoVar = new zzeo(strongBinder20);
                    }
                }
                zzj(string25, zzeoVar);
                break;
            case 21:
                String string26 = parcel.readString();
                String string27 = parcel.readString();
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface21 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface21;
                    } else {
                        zzeoVar = new zzeo(strongBinder21);
                    }
                }
                zzf(string26, string27, zzeoVar);
                break;
            case 22:
                com.google.android.gms.internal.firebase_auth.zzfr zzfrVar = (com.google.android.gms.internal.firebase_auth.zzfr) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzfr.CREATOR);
                IBinder strongBinder22 = parcel.readStrongBinder();
                if (strongBinder22 != null) {
                    IInterface iInterfaceQueryLocalInterface22 = strongBinder22.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface22 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface22;
                    } else {
                        zzeoVar = new zzeo(strongBinder22);
                    }
                }
                zza(zzfrVar, zzeoVar);
                break;
            case 23:
                PhoneAuthCredential phoneAuthCredential = (PhoneAuthCredential) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, PhoneAuthCredential.CREATOR);
                IBinder strongBinder23 = parcel.readStrongBinder();
                if (strongBinder23 != null) {
                    IInterface iInterfaceQueryLocalInterface23 = strongBinder23.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface23 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface23;
                    } else {
                        zzeoVar = new zzeo(strongBinder23);
                    }
                }
                zza(phoneAuthCredential, zzeoVar);
                break;
            case 24:
                String string28 = parcel.readString();
                PhoneAuthCredential phoneAuthCredential2 = (PhoneAuthCredential) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, PhoneAuthCredential.CREATOR);
                IBinder strongBinder24 = parcel.readStrongBinder();
                if (strongBinder24 != null) {
                    IInterface iInterfaceQueryLocalInterface24 = strongBinder24.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface24 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface24;
                    } else {
                        zzeoVar = new zzeo(strongBinder24);
                    }
                }
                zza(string28, phoneAuthCredential2, zzeoVar);
                break;
            case 25:
                String string29 = parcel.readString();
                ActionCodeSettings actionCodeSettings = (ActionCodeSettings) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, ActionCodeSettings.CREATOR);
                IBinder strongBinder25 = parcel.readStrongBinder();
                if (strongBinder25 != null) {
                    IInterface iInterfaceQueryLocalInterface25 = strongBinder25.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface25 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface25;
                    } else {
                        zzeoVar = new zzeo(strongBinder25);
                    }
                }
                zza(string29, actionCodeSettings, zzeoVar);
                break;
            case 26:
                String string30 = parcel.readString();
                ActionCodeSettings actionCodeSettings2 = (ActionCodeSettings) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, ActionCodeSettings.CREATOR);
                IBinder strongBinder26 = parcel.readStrongBinder();
                if (strongBinder26 != null) {
                    IInterface iInterfaceQueryLocalInterface26 = strongBinder26.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface26 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface26;
                    } else {
                        zzeoVar = new zzeo(strongBinder26);
                    }
                }
                zzb(string30, actionCodeSettings2, zzeoVar);
                break;
            case 27:
                String string31 = parcel.readString();
                IBinder strongBinder27 = parcel.readStrongBinder();
                if (strongBinder27 != null) {
                    IInterface iInterfaceQueryLocalInterface27 = strongBinder27.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface27 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface27;
                    } else {
                        zzeoVar = new zzeo(strongBinder27);
                    }
                }
                zzk(string31, zzeoVar);
                break;
            case 28:
                String string32 = parcel.readString();
                ActionCodeSettings actionCodeSettings3 = (ActionCodeSettings) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, ActionCodeSettings.CREATOR);
                IBinder strongBinder28 = parcel.readStrongBinder();
                if (strongBinder28 != null) {
                    IInterface iInterfaceQueryLocalInterface28 = strongBinder28.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface28 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface28;
                    } else {
                        zzeoVar = new zzeo(strongBinder28);
                    }
                }
                zzc(string32, actionCodeSettings3, zzeoVar);
                break;
            case 29:
                EmailAuthCredential emailAuthCredential = (EmailAuthCredential) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, EmailAuthCredential.CREATOR);
                IBinder strongBinder29 = parcel.readStrongBinder();
                if (strongBinder29 != null) {
                    IInterface iInterfaceQueryLocalInterface29 = strongBinder29.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface29 instanceof zzem) {
                        zzeoVar = (zzem) iInterfaceQueryLocalInterface29;
                    } else {
                        zzeoVar = new zzeo(strongBinder29);
                    }
                }
                zza(emailAuthCredential, zzeoVar);
                break;
            default:
                switch (i) {
                    case 101:
                        com.google.android.gms.internal.firebase_auth.zzcq zzcqVar = (com.google.android.gms.internal.firebase_auth.zzcq) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcq.CREATOR);
                        IBinder strongBinder30 = parcel.readStrongBinder();
                        if (strongBinder30 != null) {
                            IInterface iInterfaceQueryLocalInterface30 = strongBinder30.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface30 instanceof zzem) {
                                zzeoVar = (zzem) iInterfaceQueryLocalInterface30;
                            } else {
                                zzeoVar = new zzeo(strongBinder30);
                            }
                        }
                        zza(zzcqVar, zzeoVar);
                        break;
                    case 102:
                        com.google.android.gms.internal.firebase_auth.zzdo zzdoVar = (com.google.android.gms.internal.firebase_auth.zzdo) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdo.CREATOR);
                        IBinder strongBinder31 = parcel.readStrongBinder();
                        if (strongBinder31 != null) {
                            IInterface iInterfaceQueryLocalInterface31 = strongBinder31.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface31 instanceof zzem) {
                                zzeoVar = (zzem) iInterfaceQueryLocalInterface31;
                            } else {
                                zzeoVar = new zzeo(strongBinder31);
                            }
                        }
                        zza(zzdoVar, zzeoVar);
                        break;
                    case 103:
                        com.google.android.gms.internal.firebase_auth.zzdm zzdmVar = (com.google.android.gms.internal.firebase_auth.zzdm) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdm.CREATOR);
                        IBinder strongBinder32 = parcel.readStrongBinder();
                        if (strongBinder32 != null) {
                            IInterface iInterfaceQueryLocalInterface32 = strongBinder32.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface32 instanceof zzem) {
                                zzeoVar = (zzem) iInterfaceQueryLocalInterface32;
                            } else {
                                zzeoVar = new zzeo(strongBinder32);
                            }
                        }
                        zza(zzdmVar, zzeoVar);
                        break;
                    case 104:
                        com.google.android.gms.internal.firebase_auth.zzeg zzegVar = (com.google.android.gms.internal.firebase_auth.zzeg) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzeg.CREATOR);
                        IBinder strongBinder33 = parcel.readStrongBinder();
                        if (strongBinder33 != null) {
                            IInterface iInterfaceQueryLocalInterface33 = strongBinder33.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface33 instanceof zzem) {
                                zzeoVar = (zzem) iInterfaceQueryLocalInterface33;
                            } else {
                                zzeoVar = new zzeo(strongBinder33);
                            }
                        }
                        zza(zzegVar, zzeoVar);
                        break;
                    case 105:
                        com.google.android.gms.internal.firebase_auth.zzca zzcaVar = (com.google.android.gms.internal.firebase_auth.zzca) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzca.CREATOR);
                        IBinder strongBinder34 = parcel.readStrongBinder();
                        if (strongBinder34 != null) {
                            IInterface iInterfaceQueryLocalInterface34 = strongBinder34.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface34 instanceof zzem) {
                                zzeoVar = (zzem) iInterfaceQueryLocalInterface34;
                            } else {
                                zzeoVar = new zzeo(strongBinder34);
                            }
                        }
                        zza(zzcaVar, zzeoVar);
                        break;
                    case 106:
                        com.google.android.gms.internal.firebase_auth.zzcc zzccVar = (com.google.android.gms.internal.firebase_auth.zzcc) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcc.CREATOR);
                        IBinder strongBinder35 = parcel.readStrongBinder();
                        if (strongBinder35 != null) {
                            IInterface iInterfaceQueryLocalInterface35 = strongBinder35.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface35 instanceof zzem) {
                                zzeoVar = (zzem) iInterfaceQueryLocalInterface35;
                            } else {
                                zzeoVar = new zzeo(strongBinder35);
                            }
                        }
                        zza(zzccVar, zzeoVar);
                        break;
                    case 107:
                        com.google.android.gms.internal.firebase_auth.zzci zzciVar = (com.google.android.gms.internal.firebase_auth.zzci) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzci.CREATOR);
                        IBinder strongBinder36 = parcel.readStrongBinder();
                        if (strongBinder36 != null) {
                            IInterface iInterfaceQueryLocalInterface36 = strongBinder36.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface36 instanceof zzem) {
                                zzeoVar = (zzem) iInterfaceQueryLocalInterface36;
                            } else {
                                zzeoVar = new zzeo(strongBinder36);
                            }
                        }
                        zza(zzciVar, zzeoVar);
                        break;
                    case 108:
                        com.google.android.gms.internal.firebase_auth.zzdq zzdqVar = (com.google.android.gms.internal.firebase_auth.zzdq) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdq.CREATOR);
                        IBinder strongBinder37 = parcel.readStrongBinder();
                        if (strongBinder37 != null) {
                            IInterface iInterfaceQueryLocalInterface37 = strongBinder37.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface37 instanceof zzem) {
                                zzeoVar = (zzem) iInterfaceQueryLocalInterface37;
                            } else {
                                zzeoVar = new zzeo(strongBinder37);
                            }
                        }
                        zza(zzdqVar, zzeoVar);
                        break;
                    case 109:
                        com.google.android.gms.internal.firebase_auth.zzcs zzcsVar = (com.google.android.gms.internal.firebase_auth.zzcs) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcs.CREATOR);
                        IBinder strongBinder38 = parcel.readStrongBinder();
                        if (strongBinder38 != null) {
                            IInterface iInterfaceQueryLocalInterface38 = strongBinder38.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface38 instanceof zzem) {
                                zzeoVar = (zzem) iInterfaceQueryLocalInterface38;
                            } else {
                                zzeoVar = new zzeo(strongBinder38);
                            }
                        }
                        zza(zzcsVar, zzeoVar);
                        break;
                    default:
                        switch (i) {
                            case 111:
                                com.google.android.gms.internal.firebase_auth.zzcu zzcuVar = (com.google.android.gms.internal.firebase_auth.zzcu) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcu.CREATOR);
                                IBinder strongBinder39 = parcel.readStrongBinder();
                                if (strongBinder39 != null) {
                                    IInterface iInterfaceQueryLocalInterface39 = strongBinder39.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface39 instanceof zzem) {
                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface39;
                                    } else {
                                        zzeoVar = new zzeo(strongBinder39);
                                    }
                                }
                                zza(zzcuVar, zzeoVar);
                                break;
                            case 112:
                                com.google.android.gms.internal.firebase_auth.zzcw zzcwVar = (com.google.android.gms.internal.firebase_auth.zzcw) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcw.CREATOR);
                                IBinder strongBinder40 = parcel.readStrongBinder();
                                if (strongBinder40 != null) {
                                    IInterface iInterfaceQueryLocalInterface40 = strongBinder40.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface40 instanceof zzem) {
                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface40;
                                    } else {
                                        zzeoVar = new zzeo(strongBinder40);
                                    }
                                }
                                zza(zzcwVar, zzeoVar);
                                break;
                            case 113:
                                com.google.android.gms.internal.firebase_auth.zzec zzecVar = (com.google.android.gms.internal.firebase_auth.zzec) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzec.CREATOR);
                                IBinder strongBinder41 = parcel.readStrongBinder();
                                if (strongBinder41 != null) {
                                    IInterface iInterfaceQueryLocalInterface41 = strongBinder41.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface41 instanceof zzem) {
                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface41;
                                    } else {
                                        zzeoVar = new zzeo(strongBinder41);
                                    }
                                }
                                zza(zzecVar, zzeoVar);
                                break;
                            case 114:
                                com.google.android.gms.internal.firebase_auth.zzee zzeeVar = (com.google.android.gms.internal.firebase_auth.zzee) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzee.CREATOR);
                                IBinder strongBinder42 = parcel.readStrongBinder();
                                if (strongBinder42 != null) {
                                    IInterface iInterfaceQueryLocalInterface42 = strongBinder42.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface42 instanceof zzem) {
                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface42;
                                    } else {
                                        zzeoVar = new zzeo(strongBinder42);
                                    }
                                }
                                zza(zzeeVar, zzeoVar);
                                break;
                            case 115:
                                com.google.android.gms.internal.firebase_auth.zzda zzdaVar = (com.google.android.gms.internal.firebase_auth.zzda) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzda.CREATOR);
                                IBinder strongBinder43 = parcel.readStrongBinder();
                                if (strongBinder43 != null) {
                                    IInterface iInterfaceQueryLocalInterface43 = strongBinder43.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface43 instanceof zzem) {
                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface43;
                                    } else {
                                        zzeoVar = new zzeo(strongBinder43);
                                    }
                                }
                                zza(zzdaVar, zzeoVar);
                                break;
                            case 116:
                                com.google.android.gms.internal.firebase_auth.zzdk zzdkVar = (com.google.android.gms.internal.firebase_auth.zzdk) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdk.CREATOR);
                                IBinder strongBinder44 = parcel.readStrongBinder();
                                if (strongBinder44 != null) {
                                    IInterface iInterfaceQueryLocalInterface44 = strongBinder44.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface44 instanceof zzem) {
                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface44;
                                    } else {
                                        zzeoVar = new zzeo(strongBinder44);
                                    }
                                }
                                zza(zzdkVar, zzeoVar);
                                break;
                            case 117:
                                com.google.android.gms.internal.firebase_auth.zzck zzckVar = (com.google.android.gms.internal.firebase_auth.zzck) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzck.CREATOR);
                                IBinder strongBinder45 = parcel.readStrongBinder();
                                if (strongBinder45 != null) {
                                    IInterface iInterfaceQueryLocalInterface45 = strongBinder45.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface45 instanceof zzem) {
                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface45;
                                    } else {
                                        zzeoVar = new zzeo(strongBinder45);
                                    }
                                }
                                zza(zzckVar, zzeoVar);
                                break;
                            default:
                                switch (i) {
                                    case 119:
                                        com.google.android.gms.internal.firebase_auth.zzce zzceVar = (com.google.android.gms.internal.firebase_auth.zzce) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzce.CREATOR);
                                        IBinder strongBinder46 = parcel.readStrongBinder();
                                        if (strongBinder46 != null) {
                                            IInterface iInterfaceQueryLocalInterface46 = strongBinder46.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface46 instanceof zzem) {
                                                zzeoVar = (zzem) iInterfaceQueryLocalInterface46;
                                            } else {
                                                zzeoVar = new zzeo(strongBinder46);
                                            }
                                        }
                                        zza(zzceVar, zzeoVar);
                                        break;
                                    case 120:
                                        com.google.android.gms.internal.firebase_auth.zzby zzbyVar = (com.google.android.gms.internal.firebase_auth.zzby) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzby.CREATOR);
                                        IBinder strongBinder47 = parcel.readStrongBinder();
                                        if (strongBinder47 != null) {
                                            IInterface iInterfaceQueryLocalInterface47 = strongBinder47.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface47 instanceof zzem) {
                                                zzeoVar = (zzem) iInterfaceQueryLocalInterface47;
                                            } else {
                                                zzeoVar = new zzeo(strongBinder47);
                                            }
                                        }
                                        zza(zzbyVar, zzeoVar);
                                        break;
                                    case 121:
                                        com.google.android.gms.internal.firebase_auth.zzcg zzcgVar = (com.google.android.gms.internal.firebase_auth.zzcg) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcg.CREATOR);
                                        IBinder strongBinder48 = parcel.readStrongBinder();
                                        if (strongBinder48 != null) {
                                            IInterface iInterfaceQueryLocalInterface48 = strongBinder48.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface48 instanceof zzem) {
                                                zzeoVar = (zzem) iInterfaceQueryLocalInterface48;
                                            } else {
                                                zzeoVar = new zzeo(strongBinder48);
                                            }
                                        }
                                        zza(zzcgVar, zzeoVar);
                                        break;
                                    case 122:
                                        com.google.android.gms.internal.firebase_auth.zzdg zzdgVar = (com.google.android.gms.internal.firebase_auth.zzdg) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdg.CREATOR);
                                        IBinder strongBinder49 = parcel.readStrongBinder();
                                        if (strongBinder49 != null) {
                                            IInterface iInterfaceQueryLocalInterface49 = strongBinder49.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface49 instanceof zzem) {
                                                zzeoVar = (zzem) iInterfaceQueryLocalInterface49;
                                            } else {
                                                zzeoVar = new zzeo(strongBinder49);
                                            }
                                        }
                                        zza(zzdgVar, zzeoVar);
                                        break;
                                    case 123:
                                        com.google.android.gms.internal.firebase_auth.zzdu zzduVar = (com.google.android.gms.internal.firebase_auth.zzdu) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdu.CREATOR);
                                        IBinder strongBinder50 = parcel.readStrongBinder();
                                        if (strongBinder50 != null) {
                                            IInterface iInterfaceQueryLocalInterface50 = strongBinder50.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface50 instanceof zzem) {
                                                zzeoVar = (zzem) iInterfaceQueryLocalInterface50;
                                            } else {
                                                zzeoVar = new zzeo(strongBinder50);
                                            }
                                        }
                                        zza(zzduVar, zzeoVar);
                                        break;
                                    case 124:
                                        com.google.android.gms.internal.firebase_auth.zzcy zzcyVar = (com.google.android.gms.internal.firebase_auth.zzcy) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcy.CREATOR);
                                        IBinder strongBinder51 = parcel.readStrongBinder();
                                        if (strongBinder51 != null) {
                                            IInterface iInterfaceQueryLocalInterface51 = strongBinder51.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface51 instanceof zzem) {
                                                zzeoVar = (zzem) iInterfaceQueryLocalInterface51;
                                            } else {
                                                zzeoVar = new zzeo(strongBinder51);
                                            }
                                        }
                                        zza(zzcyVar, zzeoVar);
                                        break;
                                    default:
                                        switch (i) {
                                            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                                                com.google.android.gms.internal.firebase_auth.zzdc zzdcVar = (com.google.android.gms.internal.firebase_auth.zzdc) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdc.CREATOR);
                                                IBinder strongBinder52 = parcel.readStrongBinder();
                                                if (strongBinder52 != null) {
                                                    IInterface iInterfaceQueryLocalInterface52 = strongBinder52.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface52 instanceof zzem) {
                                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface52;
                                                    } else {
                                                        zzeoVar = new zzeo(strongBinder52);
                                                    }
                                                }
                                                zza(zzdcVar, zzeoVar);
                                                break;
                                            case 127:
                                                com.google.android.gms.internal.firebase_auth.zzdi zzdiVar = (com.google.android.gms.internal.firebase_auth.zzdi) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdi.CREATOR);
                                                IBinder strongBinder53 = parcel.readStrongBinder();
                                                if (strongBinder53 != null) {
                                                    IInterface iInterfaceQueryLocalInterface53 = strongBinder53.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface53 instanceof zzem) {
                                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface53;
                                                    } else {
                                                        zzeoVar = new zzeo(strongBinder53);
                                                    }
                                                }
                                                zza(zzdiVar, zzeoVar);
                                                break;
                                            case 128:
                                                com.google.android.gms.internal.firebase_auth.zzde zzdeVar = (com.google.android.gms.internal.firebase_auth.zzde) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzde.CREATOR);
                                                IBinder strongBinder54 = parcel.readStrongBinder();
                                                if (strongBinder54 != null) {
                                                    IInterface iInterfaceQueryLocalInterface54 = strongBinder54.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface54 instanceof zzem) {
                                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface54;
                                                    } else {
                                                        zzeoVar = new zzeo(strongBinder54);
                                                    }
                                                }
                                                zza(zzdeVar, zzeoVar);
                                                break;
                                            case 129:
                                                com.google.android.gms.internal.firebase_auth.zzds zzdsVar = (com.google.android.gms.internal.firebase_auth.zzds) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzds.CREATOR);
                                                IBinder strongBinder55 = parcel.readStrongBinder();
                                                if (strongBinder55 != null) {
                                                    IInterface iInterfaceQueryLocalInterface55 = strongBinder55.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface55 instanceof zzem) {
                                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface55;
                                                    } else {
                                                        zzeoVar = new zzeo(strongBinder55);
                                                    }
                                                }
                                                zza(zzdsVar, zzeoVar);
                                                break;
                                            case 130:
                                                com.google.android.gms.internal.firebase_auth.zzdw zzdwVar = (com.google.android.gms.internal.firebase_auth.zzdw) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdw.CREATOR);
                                                IBinder strongBinder56 = parcel.readStrongBinder();
                                                if (strongBinder56 != null) {
                                                    IInterface iInterfaceQueryLocalInterface56 = strongBinder56.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface56 instanceof zzem) {
                                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface56;
                                                    } else {
                                                        zzeoVar = new zzeo(strongBinder56);
                                                    }
                                                }
                                                zza(zzdwVar, zzeoVar);
                                                break;
                                            case 131:
                                                com.google.android.gms.internal.firebase_auth.zzea zzeaVar = (com.google.android.gms.internal.firebase_auth.zzea) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzea.CREATOR);
                                                IBinder strongBinder57 = parcel.readStrongBinder();
                                                if (strongBinder57 != null) {
                                                    IInterface iInterfaceQueryLocalInterface57 = strongBinder57.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface57 instanceof zzem) {
                                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface57;
                                                    } else {
                                                        zzeoVar = new zzeo(strongBinder57);
                                                    }
                                                }
                                                zza(zzeaVar, zzeoVar);
                                                break;
                                            case 132:
                                                com.google.android.gms.internal.firebase_auth.zzcm zzcmVar = (com.google.android.gms.internal.firebase_auth.zzcm) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcm.CREATOR);
                                                IBinder strongBinder58 = parcel.readStrongBinder();
                                                if (strongBinder58 != null) {
                                                    IInterface iInterfaceQueryLocalInterface58 = strongBinder58.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface58 instanceof zzem) {
                                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface58;
                                                    } else {
                                                        zzeoVar = new zzeo(strongBinder58);
                                                    }
                                                }
                                                zza(zzcmVar, zzeoVar);
                                                break;
                                            case 133:
                                                com.google.android.gms.internal.firebase_auth.zzdy zzdyVar = (com.google.android.gms.internal.firebase_auth.zzdy) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdy.CREATOR);
                                                IBinder strongBinder59 = parcel.readStrongBinder();
                                                if (strongBinder59 != null) {
                                                    IInterface iInterfaceQueryLocalInterface59 = strongBinder59.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface59 instanceof zzem) {
                                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface59;
                                                    } else {
                                                        zzeoVar = new zzeo(strongBinder59);
                                                    }
                                                }
                                                zza(zzdyVar, zzeoVar);
                                                break;
                                            case 134:
                                                com.google.android.gms.internal.firebase_auth.zzco zzcoVar = (com.google.android.gms.internal.firebase_auth.zzco) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzco.CREATOR);
                                                IBinder strongBinder60 = parcel.readStrongBinder();
                                                if (strongBinder60 != null) {
                                                    IInterface iInterfaceQueryLocalInterface60 = strongBinder60.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface60 instanceof zzem) {
                                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface60;
                                                    } else {
                                                        zzeoVar = new zzeo(strongBinder60);
                                                    }
                                                }
                                                zza(zzcoVar, zzeoVar);
                                                break;
                                            case 135:
                                                zzei zzeiVar = (zzei) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, zzei.CREATOR);
                                                IBinder strongBinder61 = parcel.readStrongBinder();
                                                if (strongBinder61 != null) {
                                                    IInterface iInterfaceQueryLocalInterface61 = strongBinder61.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface61 instanceof zzem) {
                                                        zzeoVar = (zzem) iInterfaceQueryLocalInterface61;
                                                    } else {
                                                        zzeoVar = new zzeo(strongBinder61);
                                                    }
                                                }
                                                zza(zzeiVar, zzeoVar);
                                                break;
                                            default:
                                                return false;
                                        }
                                }
                        }
                }
        }
        parcel2.writeNoException();
        return true;
    }
}
