package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
final class zzgq implements zzgs {
    private zzgq() {
    }

    @Override // com.google.android.gms.internal.measurement.zzgs
    public final byte[] zza(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    /* synthetic */ zzgq(zzgp zzgpVar) {
        this();
    }
}
