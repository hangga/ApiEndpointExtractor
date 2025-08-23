package com.google.android.datatransport.cct.a;

import com.google.android.datatransport.cct.a.zzg;

/* loaded from: classes.dex */
public abstract class zzp {

    public static abstract class zza {
        public abstract zza zza(com.google.android.datatransport.cct.a.zza zzaVar);

        public abstract zza zza(zzb zzbVar);

        public abstract zzp zza();
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class zzb {
        public static final zzb zza = new zzb("UNKNOWN", 0, 0);
        public static final zzb zzb = new zzb("ANDROID_FIREBASE", 1, 23);

        static {
            zzb[] zzbVarArr = {zza, zzb};
        }

        private zzb(String str, int i, int i2) {
        }
    }

    public static zza zza() {
        return new zzg.zza();
    }

    public abstract com.google.android.datatransport.cct.a.zza zzb();

    public abstract zzb zzc();
}
