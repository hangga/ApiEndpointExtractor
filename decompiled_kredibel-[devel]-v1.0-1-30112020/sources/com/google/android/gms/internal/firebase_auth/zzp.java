package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzig;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public final class zzp {

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzb extends zzig<zzb, zza> implements zzjt {
        private static final zzb zzn;
        private static volatile zzkb<zzb> zzo;
        private int zzc;
        private boolean zzg;
        private boolean zzi;
        private boolean zzj;
        private byte zzm = 2;
        private String zzd = "";
        private String zze = "";
        private zzio<String> zzf = zzig.zzad();
        private String zzh = "";
        private String zzk = "";
        private zzio<String> zzl = zzig.zzad();

        private zzb() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzb, zza> implements zzjt {
            private zza() {
                super(zzb.zzn);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        public final String zza() {
            return this.zze;
        }

        public final List<String> zzb() {
            return this.zzf;
        }

        public final int zzc() {
            return this.zzf.size();
        }

        public final boolean zzd() {
            return this.zzg;
        }

        public final String zze() {
            return this.zzh;
        }

        public final boolean zzf() {
            return this.zzi;
        }

        public final List<String> zzg() {
            return this.zzl;
        }

        public final int zzh() {
            return this.zzl.size();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0001\u0001ᔈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဇ\u0002\u0005ဈ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဈ\u0006\t\u001a", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
                case 4:
                    return zzn;
                case 5:
                    zzkb<zzb> zzaVar = zzo;
                    if (zzaVar == null) {
                        synchronized (zzb.class) {
                            zzaVar = zzo;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzn);
                                zzo = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return Byte.valueOf(this.zzm);
                case 7:
                    this.zzm = (byte) (obj != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzkb<zzb> zzi() {
            return (zzkb) zzn.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzb zzbVar = new zzb();
            zzn = zzbVar;
            zzig.zza((Class<zzb>) zzb.class, zzbVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zze extends zzig<zze, zza> implements zzjt {
        private static final zze zzn;
        private static volatile zzkb<zze> zzo;
        private int zzc;
        private long zzh;
        private boolean zzj;
        private byte zzm = 2;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzi = "";
        private String zzk = "";
        private zzio<com.google.android.gms.internal.firebase_auth.zzr> zzl = zzad();

        private zze() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zze, zza> implements zzjt {
            private zza() {
                super(zze.zzn);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        public final String zza() {
            return this.zze;
        }

        public final String zzb() {
            return this.zzf;
        }

        public final String zzc() {
            return this.zzg;
        }

        public final long zzd() {
            return this.zzh;
        }

        public final String zze() {
            return this.zzi;
        }

        public final boolean zzf() {
            return this.zzj;
        }

        public final String zzg() {
            return this.zzk;
        }

        public final List<com.google.android.gms.internal.firebase_auth.zzr> zzh() {
            return this.zzl;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0001\u0001\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဂ\u0004\u0006ဈ\u0005\u0007ဇ\u0006\bဈ\u0007\t\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", com.google.android.gms.internal.firebase_auth.zzr.class});
                case 4:
                    return zzn;
                case 5:
                    zzkb<zze> zzaVar = zzo;
                    if (zzaVar == null) {
                        synchronized (zze.class) {
                            zzaVar = zzo;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzn);
                                zzo = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return Byte.valueOf(this.zzm);
                case 7:
                    this.zzm = (byte) (obj != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzkb<zze> zzi() {
            return (zzkb) zzn.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zze zzeVar = new zze();
            zzn = zzeVar;
            zzig.zza((Class<zze>) zze.class, zzeVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzg extends zzig<zzg, zza> implements zzjt {
        private static final zzg zzg;
        private static volatile zzkb<zzg> zzh;
        private int zzc;
        private byte zzf = 2;
        private String zzd = "";
        private zzio<zzz> zze = zzad();

        private zzg() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzg, zza> implements zzjt {
            private zza() {
                super(zzg.zzg);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        public final int zza() {
            return this.zze.size();
        }

        public final zzz zza(int i) {
            return this.zze.get(i);
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzg();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0001\u0001ᔈ\u0000\u0002\u001b", new Object[]{"zzc", "zzd", "zze", zzz.class});
                case 4:
                    return zzg;
                case 5:
                    zzkb<zzg> zzaVar = zzh;
                    if (zzaVar == null) {
                        synchronized (zzg.class) {
                            zzaVar = zzh;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzg);
                                zzh = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return Byte.valueOf(this.zzf);
                case 7:
                    this.zzf = (byte) (obj != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzkb<zzg> zzb() {
            return (zzkb) zzg.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzg zzgVar = new zzg();
            zzg = zzgVar;
            zzig.zza((Class<zzg>) zzg.class, zzgVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzi extends zzig<zzi, zza> implements zzjt {
        private static final zzi zzi;
        private static volatile zzkb<zzi> zzj;
        private int zzc;
        private byte zzh = 2;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";

        private zzi() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzi, zza> implements zzjt {
            private zza() {
                super(zzi.zzi);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzi();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzi;
                case 5:
                    zzkb<zzi> zzaVar = zzj;
                    if (zzaVar == null) {
                        synchronized (zzi.class) {
                            zzaVar = zzj;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzi);
                                zzj = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return Byte.valueOf(this.zzh);
                case 7:
                    this.zzh = (byte) (obj != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzkb<zzi> zza() {
            return (zzkb) zzi.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzi zziVar = new zzi();
            zzi = zziVar;
            zzig.zza((Class<zzi>) zzi.class, zziVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzk extends zzig<zzk, zza> implements zzjt {
        private static final zzk zzj;
        private static volatile zzkb<zzk> zzk;
        private int zzc;
        private int zzg;
        private com.google.android.gms.internal.firebase_auth.zzr zzh;
        private byte zzi = 2;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";

        private zzk() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzk, zza> implements zzjt {
            private zza() {
                super(zzk.zzj);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        public final String zza() {
            return this.zze;
        }

        public final String zzb() {
            return this.zzf;
        }

        public final zzgm zzc() {
            zzgm zzgmVarZza = zzgm.zza(this.zzg);
            return zzgmVarZza == null ? zzgm.OOB_REQ_TYPE_UNSPECIFIED : zzgmVarZza;
        }

        public final boolean zzd() {
            return (this.zzc & 16) != 0;
        }

        public final com.google.android.gms.internal.firebase_auth.zzr zze() {
            com.google.android.gms.internal.firebase_auth.zzr zzrVar = this.zzh;
            return zzrVar == null ? com.google.android.gms.internal.firebase_auth.zzr.zzf() : zzrVar;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzk();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0001\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဌ\u0003\u0005ဉ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", zzgm.zzb(), "zzh"});
                case 4:
                    return zzj;
                case 5:
                    zzkb<zzk> zzaVar = zzk;
                    if (zzaVar == null) {
                        synchronized (zzk.class) {
                            zzaVar = zzk;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzj);
                                zzk = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return Byte.valueOf(this.zzi);
                case 7:
                    this.zzi = (byte) (obj != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzkb<zzk> zzf() {
            return (zzkb) zzj.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzk zzkVar = new zzk();
            zzj = zzkVar;
            zzig.zza((Class<zzk>) zzk.class, zzkVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzl extends zzig<zzl, zzb> implements zzjt {
        private static final zzl zzj;
        private static volatile zzkb<zzl> zzk;
        private int zzc;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private zza zzi;

        private zzl() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig<zza, C0013zza> implements zzjt {
            private static final zza zze;
            private static volatile zzkb<zza> zzf;
            private int zzc;
            private String zzd = "";

            private zza() {
            }

            /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
            /* renamed from: com.google.android.gms.internal.firebase_auth.zzp$zzl$zza$zza, reason: collision with other inner class name */
            public static final class C0013zza extends zzig.zzb<zza, C0013zza> implements zzjt {
                private C0013zza() {
                    super(zza.zze);
                }

                public final C0013zza zza(String str) {
                    if (this.zzb) {
                        zzb();
                        this.zzb = false;
                    }
                    ((zza) this.zza).zza(str);
                    return this;
                }

                /* synthetic */ C0013zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                    this();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void zza(String str) {
                str.getClass();
                this.zzc |= 1;
                this.zzd = str;
            }

            public static C0013zza zza() {
                return zze.zzz();
            }

            @Override // com.google.android.gms.internal.firebase_auth.zzig
            protected final Object zza(int i, Object obj, Object obj2) {
                com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
                switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                    case 1:
                        return new zza();
                    case 2:
                        return new C0013zza(zzoVar);
                    case 3:
                        return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzc", "zzd"});
                    case 4:
                        return zze;
                    case 5:
                        zzkb<zza> zzaVar = zzf;
                        if (zzaVar == null) {
                            synchronized (zza.class) {
                                zzaVar = zzf;
                                if (zzaVar == null) {
                                    zzaVar = new zzig.zza<>(zze);
                                    zzf = zzaVar;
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
                zze = zzaVar;
                zzig.zza((Class<zza>) zza.class, zzaVar);
            }
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zzb extends zzig.zzb<zzl, zzb> implements zzjt {
            private zzb() {
                super(zzl.zzj);
            }

            public final zzb zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzl) this.zza).zza(str);
                return this;
            }

            public final zzb zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzl) this.zza).zzb(str);
                return this;
            }

            public final zzb zzc(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzl) this.zza).zzc(str);
                return this;
            }

            public final zzb zza(zza zzaVar) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzl) this.zza).zza(zzaVar);
                return this;
            }

            /* synthetic */ zzb(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 8;
            this.zzg = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zzc |= 16;
            this.zzh = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zza zzaVar) {
            zzaVar.getClass();
            this.zzi = zzaVar;
            this.zzc |= 32;
        }

        public static zzb zza() {
            return zzj.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzl();
                case 2:
                    return new zzb(zzoVar);
                case 3:
                    return zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0007ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzkb<zzl> zzaVar = zzk;
                    if (zzaVar == null) {
                        synchronized (zzl.class) {
                            zzaVar = zzk;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzj);
                                zzk = zzaVar;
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
            zzl zzlVar = new zzl();
            zzj = zzlVar;
            zzig.zza((Class<zzl>) zzl.class, zzlVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzm extends zzig<zzm, zza> implements zzjt {
        private static final zzm zze;
        private static volatile zzkb<zzm> zzf;
        private int zzc;
        private String zzd = "";

        private zzm() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzm, zza> implements zzjt {
            private zza() {
                super(zzm.zze);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        public final String zza() {
            return this.zzd;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzm();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzc", "zzd"});
                case 4:
                    return zze;
                case 5:
                    zzkb<zzm> zzaVar = zzf;
                    if (zzaVar == null) {
                        synchronized (zzm.class) {
                            zzaVar = zzf;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zze);
                                zzf = zzaVar;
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

        public static zzkb<zzm> zzb() {
            return (zzkb) zze.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzm zzmVar = new zzm();
            zze = zzmVar;
            zzig.zza((Class<zzm>) zzm.class, zzmVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzo extends zzig<zzo, zza> implements zzjt {
        private static final zzo zzr;
        private static volatile zzkb<zzo> zzs;
        private int zzc;
        private long zzn;
        private boolean zzp;
        private byte zzq = 2;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private zzio<String> zzh = zzig.zzad();
        private String zzi = "";
        private zzio<com.google.android.gms.internal.firebase_auth.zzu> zzj = zzad();
        private String zzk = "";
        private String zzl = "";
        private String zzm = "";
        private String zzo = "";

        private zzo() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzo, zza> implements zzjt {
            private zza() {
                super(zzo.zzr);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        @Deprecated
        public final String zza() {
            return this.zzf;
        }

        @Deprecated
        public final String zzb() {
            return this.zzg;
        }

        public final String zzc() {
            return this.zzi;
        }

        @Deprecated
        public final List<com.google.android.gms.internal.firebase_auth.zzu> zzd() {
            return this.zzj;
        }

        @Deprecated
        public final String zze() {
            return this.zzl;
        }

        public final String zzf() {
            return this.zzm;
        }

        public final long zzg() {
            return this.zzn;
        }

        public final String zzh() {
            return this.zzo;
        }

        public final boolean zzi() {
            return this.zzp;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzo();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzr, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0002\u0001\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005\u001a\u0006ဈ\u0004\u0007\u001b\bဈ\u0005\tဈ\u0006\nဈ\u0007\u000bဂ\b\fဈ\t\rဇ\n", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", com.google.android.gms.internal.firebase_auth.zzu.class, "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
                case 4:
                    return zzr;
                case 5:
                    zzkb<zzo> zzaVar = zzs;
                    if (zzaVar == null) {
                        synchronized (zzo.class) {
                            zzaVar = zzs;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzr);
                                zzs = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return Byte.valueOf(this.zzq);
                case 7:
                    this.zzq = (byte) (obj != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzkb<zzo> zzj() {
            return (zzkb) zzr.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzo zzoVar = new zzo();
            zzr = zzoVar;
            zzig.zza((Class<zzo>) zzo.class, zzoVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzq extends zzig<zzq, zza> implements zzjt {
        private static final zzq zzl;
        private static volatile zzkb<zzq> zzm;
        private int zzc;
        private long zzi;
        private byte zzk = 2;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzj = "";

        private zzq() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzq, zza> implements zzjt {
            private zza() {
                super(zzq.zzl);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        public final String zza() {
            return this.zze;
        }

        public final String zzb() {
            return this.zzf;
        }

        public final String zzc() {
            return this.zzg;
        }

        public final String zzd() {
            return this.zzh;
        }

        public final long zze() {
            return this.zzi;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzq();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzl, "\u0001\u0007\u0000\u0001\u0001\b\u0007\u0000\u0000\u0001\u0001ᔈ\u0000\u0002ဈ\u0001\u0004ဈ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဂ\u0005\bဈ\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
                case 4:
                    return zzl;
                case 5:
                    zzkb<zzq> zzaVar = zzm;
                    if (zzaVar == null) {
                        synchronized (zzq.class) {
                            zzaVar = zzm;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzl);
                                zzm = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return Byte.valueOf(this.zzk);
                case 7:
                    this.zzk = (byte) (obj != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzkb<zzq> zzf() {
            return (zzkb) zzl.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzq zzqVar = new zzq();
            zzl = zzqVar;
            zzig.zza((Class<zzq>) zzq.class, zzqVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzs extends zzig<zzs, zza> implements zzjt {
        private static final zzs zzau;
        private static volatile zzkb<zzs> zzav;
        private boolean zzab;
        private long zzaf;
        private boolean zzah;
        private long zzak;
        private boolean zzap;
        private int zzc;
        private int zzd;
        private boolean zzh;
        private boolean zzv;
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzi = "";
        private String zzj = "";
        private String zzk = "";
        private String zzl = "";
        private String zzm = "";
        private String zzn = "";
        private String zzo = "";
        private String zzp = "";
        private String zzq = "";
        private String zzr = "";
        private String zzs = "";
        private String zzt = "";
        private String zzu = "";
        private String zzw = "";
        private String zzx = "";
        private String zzy = "";
        private String zzz = "";
        private zzio<String> zzaa = zzig.zzad();
        private String zzac = "";
        private String zzad = "";
        private String zzae = "";
        private String zzag = "";
        private String zzai = "";
        private String zzaj = "";
        private String zzal = "";
        private String zzam = "";
        private String zzan = "";
        private String zzao = "";
        private String zzaq = "";
        private String zzar = "";
        private String zzas = "";
        private zzio<com.google.android.gms.internal.firebase_auth.zzr> zzat = zzad();

        private zzs() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzs, zza> implements zzjt {
            private zza() {
                super(zzs.zzau);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        public final String zza() {
            return this.zzf;
        }

        public final String zzb() {
            return this.zzg;
        }

        public final String zzc() {
            return this.zzo;
        }

        public final String zzd() {
            return this.zzu;
        }

        public final String zze() {
            return this.zzw;
        }

        public final String zzf() {
            return this.zzx;
        }

        public final boolean zzg() {
            return this.zzab;
        }

        public final String zzh() {
            return this.zzad;
        }

        public final boolean zzi() {
            return this.zzah;
        }

        public final String zzj() {
            return this.zzai;
        }

        public final String zzk() {
            return this.zzaj;
        }

        public final long zzl() {
            return this.zzak;
        }

        public final String zzm() {
            return this.zzal;
        }

        public final String zzn() {
            return this.zzan;
        }

        public final String zzo() {
            return this.zzao;
        }

        public final boolean zzp() {
            return this.zzap;
        }

        public final String zzq() {
            return this.zzaq;
        }

        public final String zzr() {
            return this.zzar;
        }

        public final String zzs() {
            return this.zzas;
        }

        public final List<com.google.android.gms.internal.firebase_auth.zzr> zzt() {
            return this.zzat;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzs();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzau, "\u0001*\u0000\u0002\u0001-*\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fဈ\u000e\u0010ဈ\u000f\u0011ဈ\u0010\u0012ဇ\u0011\u0013ဈ\u0012\u0014ဈ\u0013\u0015ဈ\u0014\u0017ဈ\u0015\u0018\u001a\u0019ဇ\u0016\u001aဈ\u0017\u001cဈ\u0018\u001dဈ\u0019\u001eဂ\u001a\u001fဈ\u001b ဇ\u001c!ဈ\u001d\"ဈ\u001e#ဂ\u001f$ဈ %ဈ!&ဈ\"'ဈ#(ဇ$*ဈ%+ဈ&,ဈ'-\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", com.google.android.gms.internal.firebase_auth.zzr.class});
                case 4:
                    return zzau;
                case 5:
                    zzkb<zzs> zzaVar = zzav;
                    if (zzaVar == null) {
                        synchronized (zzs.class) {
                            zzaVar = zzav;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzau);
                                zzav = zzaVar;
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

        public static zzkb<zzs> zzu() {
            return (zzkb) zzau.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzs zzsVar = new zzs();
            zzau = zzsVar;
            zzig.zza((Class<zzs>) zzs.class, zzsVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzu extends zzig<zzu, zza> implements zzjt {
        private static final zzu zzj;
        private static volatile zzkb<zzu> zzk;
        private int zzc;
        private long zzg;
        private boolean zzh;
        private byte zzi = 2;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";

        private zzu() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzu, zza> implements zzjt {
            private zza() {
                super(zzu.zzj);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        public final String zza() {
            return this.zze;
        }

        public final String zzb() {
            return this.zzf;
        }

        public final long zzc() {
            return this.zzg;
        }

        public final boolean zzd() {
            return this.zzh;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzu();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0001\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzj;
                case 5:
                    zzkb<zzu> zzaVar = zzk;
                    if (zzaVar == null) {
                        synchronized (zzu.class) {
                            zzaVar = zzk;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzj);
                                zzk = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return Byte.valueOf(this.zzi);
                case 7:
                    this.zzi = (byte) (obj != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzkb<zzu> zze() {
            return (zzkb) zzj.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzu zzuVar = new zzu();
            zzj = zzuVar;
            zzig.zza((Class<zzu>) zzu.class, zzuVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzw extends zzig<zzw, zza> implements zzjt {
        private static final zzw zzs;
        private static volatile zzkb<zzw> zzt;
        private int zzc;
        private boolean zzi;
        private long zzl;
        private long zzo;
        private byte zzr = 2;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzj = "";
        private String zzk = "";
        private String zzm = "";
        private String zzn = "";
        private String zzp = "";
        private zzio<com.google.android.gms.internal.firebase_auth.zzr> zzq = zzad();

        private zzw() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzw, zza> implements zzjt {
            private zza() {
                super(zzw.zzs);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        public final String zza() {
            return this.zze;
        }

        public final String zzb() {
            return this.zzf;
        }

        public final String zzc() {
            return this.zzg;
        }

        public final String zzd() {
            return this.zzh;
        }

        public final String zze() {
            return this.zzj;
        }

        public final String zzf() {
            return this.zzn;
        }

        public final long zzg() {
            return this.zzo;
        }

        public final String zzh() {
            return this.zzp;
        }

        public final List<com.google.android.gms.internal.firebase_auth.zzr> zzi() {
            return this.zzq;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzw();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzs, "\u0001\u000e\u0000\u0001\u0001\u000f\u000e\u0000\u0001\u0001\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဈ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\fဂ\u000b\u000eဈ\f\u000f\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", com.google.android.gms.internal.firebase_auth.zzr.class});
                case 4:
                    return zzs;
                case 5:
                    zzkb<zzw> zzaVar = zzt;
                    if (zzaVar == null) {
                        synchronized (zzw.class) {
                            zzaVar = zzt;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzs);
                                zzt = zzaVar;
                            }
                        }
                    }
                    return zzaVar;
                case 6:
                    return Byte.valueOf(this.zzr);
                case 7:
                    this.zzr = (byte) (obj != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzkb<zzw> zzj() {
            return (zzkb) zzs.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }

        static {
            zzw zzwVar = new zzw();
            zzs = zzwVar;
            zzig.zza((Class<zzw>) zzw.class, zzwVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zza extends zzig<zza, C0012zza> implements zzjt {
        private static final zza zzs;
        private static volatile zzkb<zza> zzt;
        private int zzc;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzi = "";
        private String zzj = "";
        private String zzk = "";
        private String zzl = "";
        private String zzm = "";
        private String zzn = "";
        private String zzo = "";
        private String zzp = "";
        private zzio<com.google.android.gms.internal.firebase_auth.zzl> zzq = zzad();
        private String zzr = "";

        private zza() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        /* renamed from: com.google.android.gms.internal.firebase_auth.zzp$zza$zza, reason: collision with other inner class name */
        public static final class C0012zza extends zzig.zzb<zza, C0012zza> implements zzjt {
            private C0012zza() {
                super(zza.zzs);
            }

            public final C0012zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zza) this.zza).zza(str);
                return this;
            }

            public final C0012zza zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zza) this.zza).zzb(str);
                return this;
            }

            public final C0012zza zzc(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zza) this.zza).zzc(str);
                return this;
            }

            /* synthetic */ C0012zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zzc |= 8192;
            this.zzr = str;
        }

        public static C0012zza zza() {
            return zzs.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0012zza(zzoVar);
                case 3:
                    return zza(zzs, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000e\u001b\u000fဈ\r", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", com.google.android.gms.internal.firebase_auth.zzl.class, "zzr"});
                case 4:
                    return zzs;
                case 5:
                    zzkb<zza> zzaVar = zzt;
                    if (zzaVar == null) {
                        synchronized (zza.class) {
                            zzaVar = zzt;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzs);
                                zzt = zzaVar;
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
            zzs = zzaVar;
            zzig.zza((Class<zza>) zza.class, zzaVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzc extends zzig<zzc, zza> implements zzjt {
        private static final zzc zzg;
        private static volatile zzkb<zzc> zzh;
        private int zzc;
        private long zze;
        private String zzd = "";
        private String zzf = "";

        private zzc() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzc, zza> implements zzjt {
            private zza() {
                super(zzc.zzg);
            }

            public final zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzc) this.zza).zza(str);
                return this;
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 4;
            this.zzf = str;
        }

        public static zza zza() {
            return zzg.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzkb<zzc> zzaVar = zzh;
                    if (zzaVar == null) {
                        synchronized (zzc.class) {
                            zzaVar = zzh;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzg);
                                zzh = zzaVar;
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
            zzc zzcVar = new zzc();
            zzg = zzcVar;
            zzig.zza((Class<zzc>) zzc.class, zzcVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzd extends zzig<zzd, zza> implements zzjt {
        private static final zzd zzh;
        private static volatile zzkb<zzd> zzi;
        private int zzc;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";

        private zzd() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzd, zza> implements zzjt {
            private zza() {
                super(zzd.zzh);
            }

            public final zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzd) this.zza).zza(str);
                return this;
            }

            public final zza zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzd) this.zza).zzb(str);
                return this;
            }

            public final zza zzc(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzd) this.zza).zzc(str);
                return this;
            }

            public final zza zzd(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzd) this.zza).zzd(str);
                return this;
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zzc |= 4;
            this.zzf = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(String str) {
            str.getClass();
            this.zzc |= 8;
            this.zzg = str;
        }

        public static zza zza() {
            return zzh.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0006\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0006ဈ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzkb<zzd> zzaVar = zzi;
                    if (zzaVar == null) {
                        synchronized (zzd.class) {
                            zzaVar = zzi;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzh);
                                zzi = zzaVar;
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
            zzd zzdVar = new zzd();
            zzh = zzdVar;
            zzig.zza((Class<zzd>) zzd.class, zzdVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzf extends zzig<zzf, zza> implements zzjt {
        private static final zzf zzh;
        private static volatile zzkb<zzf> zzi;
        private int zzc;
        private String zzd = "";
        private zzio<String> zze = zzig.zzad();
        private zzio<String> zzf = zzig.zzad();
        private long zzg;

        private zzf() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzf, zza> implements zzjt {
            private zza() {
                super(zzf.zzh);
            }

            public final zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzf) this.zza).zza(str);
                return this;
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        public static zza zza() {
            return zzh.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001a\u0003\u001a\u0004ဂ\u0001", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzkb<zzf> zzaVar = zzi;
                    if (zzaVar == null) {
                        synchronized (zzf.class) {
                            zzaVar = zzi;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzh);
                                zzi = zzaVar;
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
            zzf zzfVar = new zzf();
            zzh = zzfVar;
            zzig.zza((Class<zzf>) zzf.class, zzfVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzh extends zzig<zzh, zza> implements zzjt {
        private static final zzh zzu;
        private static volatile zzkb<zzh> zzv;
        private int zzc;
        private int zzd;
        private boolean zzo;
        private boolean zzq;
        private boolean zzt;
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzi = "";
        private String zzj = "";
        private String zzk = "";
        private String zzl = "";
        private String zzm = "";
        private String zzn = "";
        private String zzp = "";
        private String zzr = "";
        private String zzs = "";

        private zzh() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzh, zza> implements zzjt {
            private zza() {
                super(zzh.zzu);
            }

            public final zza zza(zzgm zzgmVar) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zza(zzgmVar);
                return this;
            }

            public final zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zza(str);
                return this;
            }

            public final zza zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zzb(str);
                return this;
            }

            public final zza zzc(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zzc(str);
                return this;
            }

            public final zza zzd(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zzd(str);
                return this;
            }

            public final zza zze(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zze(str);
                return this;
            }

            public final zza zzf(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zzf(str);
                return this;
            }

            public final zza zzg(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zzg(str);
                return this;
            }

            public final zza zza(boolean z) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zza(z);
                return this;
            }

            public final zza zzh(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zzh(str);
                return this;
            }

            public final zza zzb(boolean z) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zzb(z);
                return this;
            }

            public final zza zzi(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zzi(str);
                return this;
            }

            public final zza zzj(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzh) this.zza).zzj(str);
                return this;
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzgm zzgmVar) {
            this.zzd = zzgmVar.zza();
            this.zzc |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 32;
            this.zzi = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zzc |= 64;
            this.zzj = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(String str) {
            str.getClass();
            this.zzc |= 128;
            this.zzk = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(String str) {
            str.getClass();
            this.zzc |= 256;
            this.zzl = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzf(String str) {
            str.getClass();
            this.zzc |= 512;
            this.zzm = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzg(String str) {
            str.getClass();
            this.zzc |= 1024;
            this.zzn = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zzc |= 2048;
            this.zzo = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzh(String str) {
            str.getClass();
            this.zzc |= 4096;
            this.zzp = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(boolean z) {
            this.zzc |= 8192;
            this.zzq = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzi(String str) {
            str.getClass();
            this.zzc |= 16384;
            this.zzr = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzj(String str) {
            str.getClass();
            this.zzc |= 32768;
            this.zzs = str;
        }

        public static zza zza() {
            return zzu.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzu, "\u0001\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t\u000bဈ\n\fဇ\u000b\rဈ\f\u000eဇ\r\u000fဈ\u000e\u0012ဈ\u000f\u0013ဇ\u0010", new Object[]{"zzc", "zzd", zzgm.zzb(), "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
                case 4:
                    return zzu;
                case 5:
                    zzkb<zzh> zzaVar = zzv;
                    if (zzaVar == null) {
                        synchronized (zzh.class) {
                            zzaVar = zzv;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzu);
                                zzv = zzaVar;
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
            zzh zzhVar = new zzh();
            zzu = zzhVar;
            zzig.zza((Class<zzh>) zzh.class, zzhVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzj extends zzig<zzj, zza> implements zzjt {
        private static final zzj zzi;
        private static volatile zzkb<zzj> zzj;
        private int zzc;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";

        private zzj() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzj, zza> implements zzjt {
            private zza() {
                super(zzj.zzi);
            }

            public final zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzj) this.zza).zza(str);
                return this;
            }

            public final zza zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzj) this.zza).zzb(str);
                return this;
            }

            public final zza zzc(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzj) this.zza).zzc(str);
                return this;
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zzc |= 16;
            this.zzh = str;
        }

        public static zza zza() {
            return zzi.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzj();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzi, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0006ဈ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    zzkb<zzj> zzaVar = zzj;
                    if (zzaVar == null) {
                        synchronized (zzj.class) {
                            zzaVar = zzj;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzi);
                                zzj = zzaVar;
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
            zzj zzjVar = new zzj();
            zzi = zzjVar;
            zzig.zza((Class<zzj>) zzj.class, zzjVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzn extends zzig<zzn, zzb> implements zzjt {
        private static final zzn zzab;
        private static volatile zzkb<zzn> zzac;
        private static final zzip<Integer, com.google.android.gms.internal.firebase_auth.zzv> zzu = new com.google.android.gms.internal.firebase_auth.zzq();
        private zza zzaa;
        private int zzc;
        private boolean zzk;
        private boolean zzl;
        private zzkw zzo;
        private boolean zzp;
        private long zzr;
        private boolean zzv;
        private long zzx;
        private long zzy;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private zzio<String> zzi = zzig.zzad();
        private String zzj = "";
        private String zzm = "";
        private String zzn = "";
        private String zzq = "";
        private String zzs = "";
        private zzim zzt = zzac();
        private zzio<String> zzw = zzig.zzad();
        private String zzz = "";

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig<zza, C0014zza> implements zzjt {
            private static final zza zzd;
            private static volatile zzkb<zza> zze;
            private zzio<com.google.android.gms.internal.firebase_auth.zzr> zzc = zzad();

            private zza() {
            }

            /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
            /* renamed from: com.google.android.gms.internal.firebase_auth.zzp$zzn$zza$zza, reason: collision with other inner class name */
            public static final class C0014zza extends zzig.zzb<zza, C0014zza> implements zzjt {
                private C0014zza() {
                    super(zza.zzd);
                }

                /* synthetic */ C0014zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                    this();
                }
            }

            @Override // com.google.android.gms.internal.firebase_auth.zzig
            protected final Object zza(int i, Object obj, Object obj2) {
                com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
                switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                    case 1:
                        return new zza();
                    case 2:
                        return new C0014zza(zzoVar);
                    case 3:
                        return zza(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", com.google.android.gms.internal.firebase_auth.zzr.class});
                    case 4:
                        return zzd;
                    case 5:
                        zzkb<zza> zzaVar = zze;
                        if (zzaVar == null) {
                            synchronized (zza.class) {
                                zzaVar = zze;
                                if (zzaVar == null) {
                                    zzaVar = new zzig.zza<>(zzd);
                                    zze = zzaVar;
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
                zzd = zzaVar;
                zzig.zza((Class<zza>) zza.class, zzaVar);
            }
        }

        private zzn() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zzb extends zzig.zzb<zzn, zzb> implements zzjt {
            private zzb() {
                super(zzn.zzab);
            }

            public final zzb zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzn) this.zza).zza(str);
                return this;
            }

            public final zzb zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzn) this.zza).zzb(str);
                return this;
            }

            public final zzb zzc(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzn) this.zza).zzc(str);
                return this;
            }

            public final zzb zzd(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzn) this.zza).zzd(str);
                return this;
            }

            public final zzb zze(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzn) this.zza).zze(str);
                return this;
            }

            public final zzb zzf(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzn) this.zza).zzf(str);
                return this;
            }

            public final zzb zza(Iterable<? extends com.google.android.gms.internal.firebase_auth.zzv> iterable) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzn) this.zza).zza(iterable);
                return this;
            }

            public final zzb zza(boolean z) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzn) this.zza).zza(z);
                return this;
            }

            public final zzb zzb(Iterable<String> iterable) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzn) this.zza).zzb(iterable);
                return this;
            }

            public final zzb zzg(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzn) this.zza).zzg(str);
                return this;
            }

            /* synthetic */ zzb(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 4;
            this.zzf = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zzc |= 8;
            this.zzg = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(String str) {
            str.getClass();
            this.zzc |= 16;
            this.zzh = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(String str) {
            str.getClass();
            this.zzc |= 32;
            this.zzj = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzf(String str) {
            str.getClass();
            this.zzc |= 16384;
            this.zzs = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(Iterable<? extends com.google.android.gms.internal.firebase_auth.zzv> iterable) {
            zzim zzimVar = this.zzt;
            if (!zzimVar.zza()) {
                int size = zzimVar.size();
                this.zzt = zzimVar.zza(size == 0 ? 10 : size << 1);
            }
            Iterator<? extends com.google.android.gms.internal.firebase_auth.zzv> it = iterable.iterator();
            while (it.hasNext()) {
                this.zzt.zzd(it.next().zza());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zzc |= 32768;
            this.zzv = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(Iterable<String> iterable) {
            zzio<String> zzioVar = this.zzw;
            if (!zzioVar.zza()) {
                int size = zzioVar.size();
                this.zzw = zzioVar.zza(size == 0 ? 10 : size << 1);
            }
            zzgn.zza(iterable, this.zzw);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzg(String str) {
            str.getClass();
            this.zzc |= 262144;
            this.zzz = str;
        }

        public static zzb zza() {
            return zzab.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzn();
                case 2:
                    return new zzb(zzoVar);
                case 3:
                    return zza(zzab, "\u0001\u0017\u0000\u0001\u0002\u001c\u0017\u0000\u0003\u0000\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007\u001a\bဈ\u0005\tဇ\u0006\nဇ\u0007\u000bဈ\b\fဈ\t\rဉ\n\u000eဇ\u000b\u000fဈ\f\u0010ဂ\r\u0011ဈ\u000e\u0012\u001e\u0013ဇ\u000f\u0014\u001a\u0015ဂ\u0010\u0016ဂ\u0011\u0019ဈ\u0012\u001cဉ\u0013", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", com.google.android.gms.internal.firebase_auth.zzv.zzb(), "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa"});
                case 4:
                    return zzab;
                case 5:
                    zzkb<zzn> zzaVar = zzac;
                    if (zzaVar == null) {
                        synchronized (zzn.class) {
                            zzaVar = zzac;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzab);
                                zzac = zzaVar;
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
            zzn zznVar = new zzn();
            zzab = zznVar;
            zzig.zza((Class<zzn>) zzn.class, zznVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    /* renamed from: com.google.android.gms.internal.firebase_auth.zzp$zzp, reason: collision with other inner class name */
    public static final class C0015zzp extends zzig<C0015zzp, zza> implements zzjt {
        private static final C0015zzp zzo;
        private static volatile zzkb<C0015zzp> zzp;
        private int zzc;
        private boolean zzk;
        private boolean zzm;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzi = "";
        private String zzj = "";
        private String zzl = "";
        private String zzn = "";

        private C0015zzp() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        /* renamed from: com.google.android.gms.internal.firebase_auth.zzp$zzp$zza */
        public static final class zza extends zzig.zzb<C0015zzp, zza> implements zzjt {
            private zza() {
                super(C0015zzp.zzo);
            }

            public final zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((C0015zzp) this.zza).zza(str);
                return this;
            }

            public final zza zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((C0015zzp) this.zza).zzb(str);
                return this;
            }

            public final zza zzc(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((C0015zzp) this.zza).zzc(str);
                return this;
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zzc |= 1024;
            this.zzn = str;
        }

        public static zza zza() {
            return zzo.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new C0015zzp();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzo, "\u0001\u000b\u0000\u0001\u0001\r\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဇ\u0007\tဈ\b\nဇ\t\rဈ\n", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
                case 4:
                    return zzo;
                case 5:
                    zzkb<C0015zzp> zzaVar = zzp;
                    if (zzaVar == null) {
                        synchronized (C0015zzp.class) {
                            zzaVar = zzp;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzo);
                                zzp = zzaVar;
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
            C0015zzp c0015zzp = new C0015zzp();
            zzo = c0015zzp;
            zzig.zza((Class<C0015zzp>) C0015zzp.class, c0015zzp);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzr extends zzig<zzr, zza> implements zzjt {
        private static final zzr zzq;
        private static volatile zzkb<zzr> zzr;
        private int zzc;
        private boolean zzg;
        private long zzj;
        private boolean zzl;
        private boolean zzm;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzh = "";
        private String zzi = "";
        private String zzk = "";
        private boolean zzn = true;
        private String zzo = "";
        private String zzp = "";

        private zzr() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzr, zza> implements zzjt {
            private zza() {
                super(zzr.zzq);
            }

            public final zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzr) this.zza).zza(str);
                return this;
            }

            public final zza zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzr) this.zza).zzb(str);
                return this;
            }

            public final zza zzc(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzr) this.zza).zzc(str);
                return this;
            }

            public final zza zzd(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzr) this.zza).zzd(str);
                return this;
            }

            public final zza zza(boolean z) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzr) this.zza).zza(z);
                return this;
            }

            public final zza zzb(boolean z) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzr) this.zza).zzb(z);
                return this;
            }

            public final zza zzc(boolean z) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzr) this.zza).zzc(z);
                return this;
            }

            public final zza zze(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzr) this.zza).zze(str);
                return this;
            }

            public final zza zzf(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzr) this.zza).zzf(str);
                return this;
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zzc |= 16;
            this.zzh = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(String str) {
            str.getClass();
            this.zzc |= 128;
            this.zzk = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zzc |= 256;
            this.zzl = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(boolean z) {
            this.zzc |= 512;
            this.zzm = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(boolean z) {
            this.zzc |= 1024;
            this.zzn = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(String str) {
            str.getClass();
            this.zzc |= 2048;
            this.zzo = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzf(String str) {
            str.getClass();
            this.zzc |= 4096;
            this.zzp = str;
        }

        public static zza zza() {
            return zzq.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzr();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzq, "\u0001\r\u0000\u0001\u0001\u000f\r\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဂ\u0006\bဈ\u0007\tဇ\b\nဇ\t\u000bဇ\n\rဈ\u000b\u000fဈ\f", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
                case 4:
                    return zzq;
                case 5:
                    zzkb<zzr> zzaVar = zzr;
                    if (zzaVar == null) {
                        synchronized (zzr.class) {
                            zzaVar = zzr;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzq);
                                zzr = zzaVar;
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
            zzr zzrVar = new zzr();
            zzq = zzrVar;
            zzig.zza((Class<zzr>) zzr.class, zzrVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzt extends zzig<zzt, zza> implements zzjt {
        private static final zzt zzi;
        private static volatile zzkb<zzt> zzj;
        private int zzc;
        private boolean zzf;
        private long zzg;
        private String zzd = "";
        private String zze = "";
        private String zzh = "";

        private zzt() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzt, zza> implements zzjt {
            private zza() {
                super(zzt.zzi);
            }

            public final zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzt) this.zza).zza(str);
                return this;
            }

            public final zza zza(boolean z) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzt) this.zza).zza(true);
                return this;
            }

            public final zza zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzt) this.zza).zzb(str);
                return this;
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zzc |= 4;
            this.zzf = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 16;
            this.zzh = str;
        }

        public static zza zza() {
            return zzi.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzt();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004ဂ\u0003\u0005ဈ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    zzkb<zzt> zzaVar = zzj;
                    if (zzaVar == null) {
                        synchronized (zzt.class) {
                            zzaVar = zzj;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzi);
                                zzj = zzaVar;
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
            zzt zztVar = new zzt();
            zzi = zztVar;
            zzig.zza((Class<zzt>) zzt.class, zztVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzv extends zzig<zzv, zza> implements zzjt {
        private static final zzv zzo;
        private static volatile zzkb<zzv> zzp;
        private int zzc;
        private long zzk;
        private boolean zzm;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzi = "";
        private String zzj = "";
        private String zzl = "";
        private String zzn = "";

        private zzv() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzv, zza> implements zzjt {
            private zza() {
                super(zzv.zzo);
            }

            public final zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzv) this.zza).zza(str);
                return this;
            }

            public final zza zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzv) this.zza).zzb(str);
                return this;
            }

            public final zza zza(boolean z) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzv) this.zza).zza(z);
                return this;
            }

            public final zza zzc(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzv) this.zza).zzc(str);
                return this;
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zzc |= 512;
            this.zzm = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zzc |= 1024;
            this.zzn = str;
        }

        public static zza zza() {
            return zzo.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzv();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzo, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\tဈ\b\nဇ\t\u000bဈ\n", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
                case 4:
                    return zzo;
                case 5:
                    zzkb<zzv> zzaVar = zzp;
                    if (zzaVar == null) {
                        synchronized (zzv.class) {
                            zzaVar = zzp;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzo);
                                zzp = zzaVar;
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
            zzv zzvVar = new zzv();
            zzo = zzvVar;
            zzig.zza((Class<zzv>) zzv.class, zzvVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzx extends zzig<zzx, zza> implements zzjt {
        private static final zzx zzl;
        private static volatile zzkb<zzx> zzm;
        private int zzc;
        private int zzj;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzi = "";
        private String zzk = "";

        private zzx() {
        }

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzx, zza> implements zzjt {
            private zza() {
                super(zzx.zzl);
            }

            public final zza zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzx) this.zza).zza(str);
                return this;
            }

            public final zza zzb(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzx) this.zza).zzb(str);
                return this;
            }

            public final zza zzc(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzx) this.zza).zzc(str);
                return this;
            }

            public final zza zzd(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzx) this.zza).zzd(str);
                return this;
            }

            public final zza zze(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzx) this.zza).zze(str);
                return this;
            }

            public final zza zza(zzaa zzaaVar) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zzx) this.zza).zza(zzaaVar);
                return this;
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zzc |= 4;
            this.zzf = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(String str) {
            str.getClass();
            this.zzc |= 8;
            this.zzg = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(String str) {
            str.getClass();
            this.zzc |= 32;
            this.zzi = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzaa zzaaVar) {
            this.zzj = zzaaVar.zza();
            this.zzc |= 64;
        }

        public static zza zza() {
            return zzl.zzz();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzx();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဌ\u0006\bဈ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzaa.zzb(), "zzk"});
                case 4:
                    return zzl;
                case 5:
                    zzkb<zzx> zzaVar = zzm;
                    if (zzaVar == null) {
                        synchronized (zzx.class) {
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
            zzx zzxVar = new zzx();
            zzl = zzxVar;
            zzig.zza((Class<zzx>) zzx.class, zzxVar);
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static final class zzy extends zzig<zzy, zza> implements zzjt {
        private static final zzy zzn;
        private static volatile zzkb<zzy> zzo;
        private int zzc;
        private long zzf;
        private boolean zzh;
        private long zzk;
        private long zzm;
        private String zzd = "";
        private String zze = "";
        private String zzg = "";
        private String zzi = "";
        private String zzj = "";
        private String zzl = "";

        /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
        public static final class zza extends zzig.zzb<zzy, zza> implements zzjt {
            private zza() {
                super(zzy.zzn);
            }

            /* synthetic */ zza(com.google.android.gms.internal.firebase_auth.zzo zzoVar) {
                this();
            }
        }

        static {
            zzy zzyVar = new zzy();
            zzn = zzyVar;
            zzig.zza((Class<zzy>) zzy.class, zzyVar);
        }

        private zzy() {
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzig
        protected final Object zza(int i, Object obj, Object obj2) {
            com.google.android.gms.internal.firebase_auth.zzo zzoVar = null;
            switch (com.google.android.gms.internal.firebase_auth.zzo.zza[i - 1]) {
                case 1:
                    return new zzy();
                case 2:
                    return new zza(zzoVar);
                case 3:
                    return zza(zzn, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဈ\u0003\u0005ဇ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\tဈ\b\nဂ\t", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
                case 4:
                    return zzn;
                case 5:
                    zzkb<zzy> zzaVar = zzo;
                    if (zzaVar == null) {
                        synchronized (zzy.class) {
                            zzaVar = zzo;
                            if (zzaVar == null) {
                                zzaVar = new zzig.zza<>(zzn);
                                zzo = zzaVar;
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

        public final String zzd() {
            return this.zzg;
        }

        public final boolean zze() {
            return this.zzh;
        }

        public final String zzf() {
            return this.zzi;
        }

        public final String zzg() {
            return this.zzj;
        }

        public final long zzh() {
            return this.zzk;
        }

        public final String zzi() {
            return this.zzl;
        }

        public final String zza() {
            return this.zzd;
        }

        public final String zzb() {
            return this.zze;
        }

        public final long zzc() {
            return this.zzf;
        }

        public static zzkb<zzy> zzj() {
            return (zzkb) zzn.zza(zzig.zze.zzg, (Object) null, (Object) null);
        }
    }
}
