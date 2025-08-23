package com.google.android.gms.internal.firebase_auth;

import java.util.Arrays;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzbn<K, V> {
    private Object[] zza;
    private int zzb;
    private boolean zzc;

    public zzbn() {
        this(4);
    }

    private zzbn(int i) {
        this.zza = new Object[8];
        this.zzb = 0;
        this.zzc = false;
    }

    public final zzbn<K, V> zza(K k, V v) {
        int i = (this.zzb + 1) << 1;
        Object[] objArr = this.zza;
        if (i > objArr.length) {
            int length = objArr.length;
            if (i < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = length + (length >> 1) + 1;
            if (iHighestOneBit < i) {
                iHighestOneBit = Integer.highestOneBit(i - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                iHighestOneBit = Integer.MAX_VALUE;
            }
            this.zza = Arrays.copyOf(objArr, iHighestOneBit);
            this.zzc = false;
        }
        zzbe.zza(k, v);
        Object[] objArr2 = this.zza;
        int i2 = this.zzb;
        objArr2[i2 * 2] = k;
        objArr2[(i2 * 2) + 1] = v;
        this.zzb = i2 + 1;
        return this;
    }

    public final zzbk<K, V> zza() {
        this.zzc = true;
        return zzbo.zza(this.zzb, this.zza);
    }
}
