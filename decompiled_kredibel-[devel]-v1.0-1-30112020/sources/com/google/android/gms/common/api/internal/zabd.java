package com.google.android.gms.common.api.internal;

/* compiled from: com.google.android.gms:play-services-base@@17.1.0 */
/* loaded from: classes.dex */
abstract class zabd {
    private final zabb zahq;

    protected zabd(zabb zabbVar) {
        this.zahq = zabbVar;
    }

    protected abstract void zaal();

    public final void zaa(zabe zabeVar) {
        zabeVar.zaer.lock();
        try {
            if (zabeVar.zahu != this.zahq) {
                return;
            }
            zaal();
        } finally {
            zabeVar.zaer.unlock();
        }
    }
}
