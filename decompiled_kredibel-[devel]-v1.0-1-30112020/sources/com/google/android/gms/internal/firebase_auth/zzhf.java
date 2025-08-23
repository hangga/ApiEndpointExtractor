package com.google.android.gms.internal.firebase_auth;

import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
class zzhf extends zzhg {
    protected final byte[] zzb;

    zzhf(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException();
        }
        this.zzb = bArr;
    }

    protected int zze() {
        return 0;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgv
    public byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgv
    byte zzb(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgv
    public int zza() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgv
    public final zzgv zza(int i, int i2) {
        int iZzb = zzb(0, i2, zza());
        if (iZzb == 0) {
            return zzgv.zza;
        }
        return new zzhc(this.zzb, zze(), iZzb);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgv
    final void zza(zzgw zzgwVar) throws IOException {
        zzgwVar.zza(this.zzb, zze(), zza());
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgv
    protected final String zza(Charset charset) {
        return new String(this.zzb, zze(), zza(), charset);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgv
    public final boolean zzc() {
        int iZze = zze();
        return zzli.zza(this.zzb, iZze, zza() + iZze);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgv
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgv) || zza() != ((zzgv) obj).zza()) {
            return false;
        }
        if (zza() == 0) {
            return true;
        }
        if (obj instanceof zzhf) {
            zzhf zzhfVar = (zzhf) obj;
            int iZzd = zzd();
            int iZzd2 = zzhfVar.zzd();
            if (iZzd == 0 || iZzd2 == 0 || iZzd == iZzd2) {
                return zza(zzhfVar, 0, zza());
            }
            return false;
        }
        return obj.equals(this);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhg
    final boolean zza(zzgv zzgvVar, int i, int i2) {
        if (i2 > zzgvVar.zza()) {
            int iZza = zza();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(iZza);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 > zzgvVar.zza()) {
            int iZza2 = zzgvVar.zza();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(iZza2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (zzgvVar instanceof zzhf) {
            zzhf zzhfVar = (zzhf) zzgvVar;
            byte[] bArr = this.zzb;
            byte[] bArr2 = zzhfVar.zzb;
            int iZze = zze() + i2;
            int iZze2 = zze();
            int iZze3 = zzhfVar.zze();
            while (iZze2 < iZze) {
                if (bArr[iZze2] != bArr2[iZze3]) {
                    return false;
                }
                iZze2++;
                iZze3++;
            }
            return true;
        }
        return zzgvVar.zza(0, i2).equals(zza(0, i2));
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgv
    protected final int zza(int i, int i2, int i3) {
        return zzii.zza(i, this.zzb, zze(), i3);
    }
}
