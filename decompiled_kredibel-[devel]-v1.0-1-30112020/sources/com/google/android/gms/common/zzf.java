package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* compiled from: com.google.android.gms:play-services-basement@@17.1.1 */
/* loaded from: classes.dex */
abstract class zzf extends zzd {
    private static final WeakReference<byte[]> zzah = new WeakReference<>(null);
    private WeakReference<byte[]> zzag;

    zzf(byte[] bArr) {
        super(bArr);
        this.zzag = zzah;
    }

    protected abstract byte[] zzd();

    @Override // com.google.android.gms.common.zzd
    final byte[] getBytes() {
        byte[] bArrZzd;
        synchronized (this) {
            bArrZzd = this.zzag.get();
            if (bArrZzd == null) {
                bArrZzd = zzd();
                this.zzag = new WeakReference<>(bArrZzd);
            }
        }
        return bArrZzd;
    }
}
