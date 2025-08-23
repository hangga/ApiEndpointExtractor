package com.google.android.gms.internal.measurement;

import android.content.Context;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
final class zzcp extends zzdk {
    private final Context zza;
    private final zzeb<zzdx<zzcy>> zzb;

    zzcp(Context context, @Nullable zzeb<zzdx<zzcy>> zzebVar) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.zza = context;
        this.zzb = zzebVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzdk
    @Nullable
    final zzeb<zzdx<zzcy>> zzb() {
        return this.zzb;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 46 + String.valueOf(strValueOf2).length());
        sb.append("FlagsContext{context=");
        sb.append(strValueOf);
        sb.append(", hermeticFileOverrides=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        zzeb<zzdx<zzcy>> zzebVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzdk) {
            zzdk zzdkVar = (zzdk) obj;
            if (this.zza.equals(zzdkVar.zza()) && ((zzebVar = this.zzb) != null ? zzebVar.equals(zzdkVar.zzb()) : zzdkVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        zzeb<zzdx<zzcy>> zzebVar = this.zzb;
        return iHashCode ^ (zzebVar == null ? 0 : zzebVar.hashCode());
    }
}
