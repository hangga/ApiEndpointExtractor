package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzig;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzlv {

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzb extends zzig<zzb, zza> implements zzjt {
        private static final zzb zzk;
        private static volatile zzkb<zzb> zzl;
        private long zzd;
        private long zzi;
        private String zzc = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzj = "";

        private zzb() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzb, zza> implements zzjt {
            private zza() {
                super(zzb.zzk);
            }

            /* synthetic */ zza(zzlx zzlxVar) {
                this();
            }
        }

        public final String zza() {
            return this.zzc;
        }

        public final long zzb() {
            return this.zzd;
        }

        public final String zzc() {
            return this.zze;
        }

        public final String zzd() {
            return this.zzf;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            zzlx zzlxVar = null;
            switch (zzlx.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzlxVar);
                case 3:
                    return zza(zzk, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007\u0002\bȈ", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
                case 4:
                    return zzk;
                case 5:
                    zzkb<zzb> zzaVar = zzl;
                    if (zzaVar == null) {
                        synchronized (zzb.class) {
                            zzaVar = zzl;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzk);
                                zzl = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzkb<zzb> zze() {
            return (zzkb) zzk.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzb zzbVar = new zzb();
            zzk = zzbVar;
            zzig.zza((Class<zzb>) zzb.class, zzbVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zza extends zzig<zza, C0011zza> implements zzjt {
        private static final zza zzl;
        private static volatile zzkb<zza> zzm;
        private String zzc = "";
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private zzio<String> zzg = zzig.zzad();
        private String zzh = "";
        private String zzi = "";
        private String zzj = "";
        private String zzk = "";

        private zza() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        /* renamed from: com.google.android.gms.internal.firebase_auth.zzlv$zza$zza, reason: collision with other inner class name */
        public static final class C0011zza extends zzig.zzb<zza, C0011zza> implements zzjt {
            private C0011zza() {
                super(zza.zzl);
            }

            public final C0011zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zza) this.zza).zza(str);
                return this;
            }

            public final C0011zza zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zza) this.zza).zzb(str);
                return this;
            }

            /* synthetic */ C0011zza(zzlx zzlxVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zze = str;
        }

        public static C0011zza zza() {
            return zzl.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            zzlx zzlxVar = null;
            switch (zzlx.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0011zza(zzlxVar);
                case 3:
                    return zza(zzl, "\u0000\t\u0000\u0000\u0001\u000b\t\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0006Ȉ\u0007Ț\bȈ\tȈ\nȈ\u000bȈ", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
                case 4:
                    return zzl;
                case 5:
                    zzkb<zza> zzaVar = zzm;
                    if (zzaVar == null) {
                        synchronized (zza.class) {
                            zzaVar = zzm;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzl);
                                zzm = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zza zzaVar = new zza();
            zzl = zzaVar;
            zzig.zza((Class<zza>) zza.class, zzaVar);
        }
    }
}
