package com.google.android.gms.common;

import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-basement@@17.1.1 */
/* loaded from: classes.dex */
final class zzg extends zzd {
    private final byte[] zzai;

    zzg(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.zzai = bArr;
    }

    @Override // com.google.android.gms.common.zzd
    final byte[] getBytes() {
        return this.zzai;
    }
}
