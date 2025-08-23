package com.google.android.gms.internal.measurement;

import java.io.IOException;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
final class zzgi {
    static int zza(byte[] bArr, int i, zzgl zzglVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zza(b, bArr, i2, zzglVar);
        }
        zzglVar.zza = b;
        return i2;
    }

    static int zza(int i, byte[] bArr, int i2, zzgl zzglVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzglVar.zza = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzglVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & ByteCompanionObject.MAX_VALUE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzglVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & ByteCompanionObject.MAX_VALUE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzglVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzglVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int zzb(byte[] bArr, int i, zzgl zzglVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zzglVar.zzb = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & ByteCompanionObject.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        zzglVar.zzb = j2;
        return i3;
    }

    static int zza(byte[] bArr, int i) {
        return ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16);
    }

    static long zzb(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    static double zzc(byte[] bArr, int i) {
        return Double.longBitsToDouble(zzb(bArr, i));
    }

    static float zzd(byte[] bArr, int i) {
        return Float.intBitsToFloat(zza(bArr, i));
    }

    static int zzc(byte[] bArr, int i, zzgl zzglVar) throws zzig {
        int iZza = zza(bArr, i, zzglVar);
        int i2 = zzglVar.zza;
        if (i2 < 0) {
            throw zzig.zzb();
        }
        if (i2 == 0) {
            zzglVar.zzc = "";
            return iZza;
        }
        zzglVar.zzc = new String(bArr, iZza, i2, zzhx.zza);
        return iZza + i2;
    }

    static int zzd(byte[] bArr, int i, zzgl zzglVar) throws zzig {
        int iZza = zza(bArr, i, zzglVar);
        int i2 = zzglVar.zza;
        if (i2 < 0) {
            throw zzig.zzb();
        }
        if (i2 == 0) {
            zzglVar.zzc = "";
            return iZza;
        }
        zzglVar.zzc = zzkw.zzb(bArr, iZza, i2);
        return iZza + i2;
    }

    static int zze(byte[] bArr, int i, zzgl zzglVar) throws zzig {
        int iZza = zza(bArr, i, zzglVar);
        int i2 = zzglVar.zza;
        if (i2 < 0) {
            throw zzig.zzb();
        }
        if (i2 > bArr.length - iZza) {
            throw zzig.zza();
        }
        if (i2 == 0) {
            zzglVar.zzc = zzgm.zza;
            return iZza;
        }
        zzglVar.zzc = zzgm.zza(bArr, iZza, i2);
        return iZza + i2;
    }

    static int zza(zzjv zzjvVar, byte[] bArr, int i, int i2, zzgl zzglVar) throws IOException {
        int iZza = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZza = zza(i3, bArr, iZza, zzglVar);
            i3 = zzglVar.zza;
        }
        int i4 = iZza;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzig.zza();
        }
        Object objZza = zzjvVar.zza();
        int i5 = i3 + i4;
        zzjvVar.zza(objZza, bArr, i4, i5, zzglVar);
        zzjvVar.zzc(objZza);
        zzglVar.zzc = objZza;
        return i5;
    }

    static int zza(zzjv zzjvVar, byte[] bArr, int i, int i2, int i3, zzgl zzglVar) throws IOException {
        zzjk zzjkVar = (zzjk) zzjvVar;
        Object objZza = zzjkVar.zza();
        int iZza = zzjkVar.zza((zzjk) objZza, bArr, i, i2, i3, zzglVar);
        zzjkVar.zzc((zzjk) objZza);
        zzglVar.zzc = objZza;
        return iZza;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzid<?> zzidVar, zzgl zzglVar) {
        zzhy zzhyVar = (zzhy) zzidVar;
        int iZza = zza(bArr, i2, zzglVar);
        zzhyVar.zzd(zzglVar.zza);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzglVar);
            if (i != zzglVar.zza) {
                break;
            }
            iZza = zza(bArr, iZza2, zzglVar);
            zzhyVar.zzd(zzglVar.zza);
        }
        return iZza;
    }

    static int zza(byte[] bArr, int i, zzid<?> zzidVar, zzgl zzglVar) throws IOException {
        zzhy zzhyVar = (zzhy) zzidVar;
        int iZza = zza(bArr, i, zzglVar);
        int i2 = zzglVar.zza + iZza;
        while (iZza < i2) {
            iZza = zza(bArr, iZza, zzglVar);
            zzhyVar.zzd(zzglVar.zza);
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzig.zza();
    }

    static int zza(zzjv<?> zzjvVar, int i, byte[] bArr, int i2, int i3, zzid<?> zzidVar, zzgl zzglVar) throws IOException {
        int iZza = zza(zzjvVar, bArr, i2, i3, zzglVar);
        zzidVar.add(zzglVar.zzc);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzglVar);
            if (i != zzglVar.zza) {
                break;
            }
            iZza = zza(zzjvVar, bArr, iZza2, i3, zzglVar);
            zzidVar.add(zzglVar.zzc);
        }
        return iZza;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzkq zzkqVar, zzgl zzglVar) throws zzig {
        if ((i >>> 3) == 0) {
            throw zzig.zzd();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzb = zzb(bArr, i2, zzglVar);
            zzkqVar.zza(i, Long.valueOf(zzglVar.zzb));
            return iZzb;
        }
        if (i4 == 1) {
            zzkqVar.zza(i, Long.valueOf(zzb(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZza = zza(bArr, i2, zzglVar);
            int i5 = zzglVar.zza;
            if (i5 < 0) {
                throw zzig.zzb();
            }
            if (i5 > bArr.length - iZza) {
                throw zzig.zza();
            }
            if (i5 == 0) {
                zzkqVar.zza(i, zzgm.zza);
            } else {
                zzkqVar.zza(i, zzgm.zza(bArr, iZza, i5));
            }
            return iZza + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zzkqVar.zza(i, Integer.valueOf(zza(bArr, i2)));
                return i2 + 4;
            }
            throw zzig.zzd();
        }
        zzkq zzkqVarZzb = zzkq.zzb();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iZza2 = zza(bArr, i2, zzglVar);
            int i8 = zzglVar.zza;
            i7 = i8;
            if (i8 == i6) {
                i2 = iZza2;
                break;
            }
            int iZza3 = zza(i7, bArr, iZza2, i3, zzkqVarZzb, zzglVar);
            i7 = i8;
            i2 = iZza3;
        }
        if (i2 > i3 || i7 != i6) {
            throw zzig.zzg();
        }
        zzkqVar.zza(i, zzkqVarZzb);
        return i2;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzgl zzglVar) throws zzig {
        if ((i >>> 3) == 0) {
            throw zzig.zzd();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzb(bArr, i2, zzglVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zza(bArr, i2, zzglVar) + zzglVar.zza;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzig.zzd();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = zza(bArr, i2, zzglVar);
            i6 = zzglVar.zza;
            if (i6 == i5) {
                break;
            }
            i2 = zza(i6, bArr, i2, i3, zzglVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzig.zzg();
        }
        return i2;
    }
}
