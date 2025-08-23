package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzig;
import com.google.android.gms.internal.firebase_auth.zzig.zzb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public abstract class zzig<MessageType extends zzig<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzgn<MessageType, BuilderType> {
    private static Map<Object, zzig<?, ?>> zzd = new ConcurrentHashMap();
    protected zzlc zzb = zzlc.zza();
    private int zzc = -1;

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    static final class zzc implements zzib<zzc> {
        @Override // com.google.android.gms.internal.firebase_auth.zzib
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzib
        public final zzlq zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzib
        public final zzlt zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzib
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzib
        public final boolean zze() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzib
        public final zzjq zza(zzjq zzjqVar, zzjr zzjrVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzib
        public final zzjx zza(zzjx zzjxVar, zzjx zzjxVar2) {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static abstract class zzd<MessageType extends zzd<MessageType, BuilderType>, BuilderType> extends zzig<MessageType, BuilderType> implements zzjt {
        protected zzhz<zzc> zzc = zzhz.zza();
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public enum zze {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        private static final /* synthetic */ int[] zzl = {zza, zzb, zzc, zzd, zze, zzf, zzg};
        public static final int zzh = 1;
        public static final int zzi = 2;
        private static final /* synthetic */ int[] zzm = {zzh, zzi};
        public static final int zzj = 1;
        public static final int zzk = 2;
        private static final /* synthetic */ int[] zzn = {zzj, zzk};

        public static int[] zza() {
            return (int[]) zzl.clone();
        }
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static class zzf<ContainingType extends zzjr, Type> extends zzhu<ContainingType, Type> {
    }

    protected abstract Object zza(int i, Object obj, Object obj2);

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static class zza<T extends zzig<T, ?>> extends zzgs<T> {
        private final T zza;

        public zza(T t) {
            this.zza = t;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzkb
        public final /* synthetic */ Object zza(zzhh zzhhVar, zzht zzhtVar) throws zzir {
            return zzig.zza(this.zza, zzhhVar, zzhtVar);
        }
    }

    public String toString() {
        return zzjs.zza(this, super.toString());
    }

    public int hashCode() {
        if (this.zza != 0) {
            return this.zza;
        }
        this.zza = zzkd.zza().zza((zzkd) this).zza(this);
        return this.zza;
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
    public static abstract class zzb<MessageType extends zzig<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzgq<MessageType, BuilderType> {
        protected MessageType zza;
        protected boolean zzb = false;
        private final MessageType zzc;

        protected zzb(MessageType messagetype) {
            this.zzc = messagetype;
            this.zza = (MessageType) messagetype.zza(zze.zzd, null, null);
        }

        protected void zzb() {
            MessageType messagetype = (MessageType) this.zza.zza(zze.zzd, null, null);
            zza(messagetype, this.zza);
            this.zza = messagetype;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzjt
        public final boolean zzaa() {
            return zzig.zza(this.zza, false);
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzjq
        /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public MessageType zze() {
            if (this.zzb) {
                return this.zza;
            }
            MessageType messagetype = this.zza;
            zzkd.zza().zza((zzkd) messagetype).zzb(messagetype);
            this.zzb = true;
            return this.zza;
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzjq
        /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
        public final MessageType zzf() {
            MessageType messagetype = (MessageType) zze();
            if (messagetype.zzaa()) {
                return messagetype;
            }
            throw new zzla(messagetype);
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzgq
        public final BuilderType zza(MessageType messagetype) {
            if (this.zzb) {
                zzb();
                this.zzb = false;
            }
            zza(this.zza, messagetype);
            return this;
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzkd.zza().zza((zzkd) messagetype).zzb(messagetype, messagetype2);
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzgq
        /* renamed from: zza */
        public final /* synthetic */ zzgq clone() {
            return (zzb) clone();
        }

        @Override // com.google.android.gms.internal.firebase_auth.zzjt
        public final /* synthetic */ zzjr zzag() {
            return this.zzc;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.firebase_auth.zzgq
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zzb zzbVar = (zzb) this.zzc.zza(zze.zze, null, null);
            zzbVar.zza((zzb) zze());
            return zzbVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzkd.zza().zza((zzkd) this).zza(this, (zzig<MessageType, BuilderType>) obj);
        }
        return false;
    }

    protected final <MessageType extends zzig<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zzz() {
        return (BuilderType) zza(zze.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjt
    public final boolean zzaa() {
        return zza(this, Boolean.TRUE.booleanValue());
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgn
    final int zzy() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzgn
    final void zzb(int i) {
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjr
    public final void zza(zzhq zzhqVar) throws IOException {
        zzkd.zza().zza((zzkd) this).zza((zzkh) this, (zzlw) zzhs.zza(zzhqVar));
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjr
    public final int zzab() {
        if (this.zzc == -1) {
            this.zzc = zzkd.zza().zza((zzkd) this).zzd(this);
        }
        return this.zzc;
    }

    static <T extends zzig<?, ?>> T zza(Class<T> cls) throws ClassNotFoundException {
        zzig<?, ?> zzigVar = zzd.get(cls);
        if (zzigVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzigVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzigVar == null) {
            zzigVar = (T) ((zzig) zzlf.zza(cls)).zza(zze.zzf, (Object) null, (Object) null);
            if (zzigVar == null) {
                throw new IllegalStateException();
            }
            zzd.put(cls, zzigVar);
        }
        return (T) zzigVar;
    }

    protected static <T extends zzig<?, ?>> void zza(Class<T> cls, T t) {
        zzd.put(cls, t);
    }

    protected static Object zza(zzjr zzjrVar, String str, Object[] objArr) {
        return new zzkf(zzjrVar, str, objArr);
    }

    static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final <T extends zzig<T, ?>> boolean zza(T t, boolean z) {
        byte bByteValue = ((Byte) t.zza(zze.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzc = zzkd.zza().zza((zzkd) t).zzc(t);
        if (z) {
            t.zza(zze.zzb, zZzc ? t : null, null);
        }
        return zZzc;
    }

    protected static zzim zzac() {
        return zzij.zzd();
    }

    protected static <E> zzio<E> zzad() {
        return zzkc.zzd();
    }

    static <T extends zzig<T, ?>> T zza(T t, zzhh zzhhVar, zzht zzhtVar) throws zzir {
        T t2 = (T) t.zza(zze.zzd, null, null);
        try {
            zzkh zzkhVarZza = zzkd.zza().zza((zzkd) t2);
            zzkhVarZza.zza(t2, zzho.zza(zzhhVar), zzhtVar);
            zzkhVarZza.zzb(t2);
            return t2;
        } catch (IOException e) {
            if (e.getCause() instanceof zzir) {
                throw ((zzir) e.getCause());
            }
            throw new zzir(e.getMessage()).zza(t2);
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof zzir) {
                throw ((zzir) e2.getCause());
            }
            throw e2;
        }
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjr
    public final /* synthetic */ zzjq zzae() {
        zzb zzbVar = (zzb) zza(zze.zze, (Object) null, (Object) null);
        zzbVar.zza((zzb) this);
        return zzbVar;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjr
    public final /* synthetic */ zzjq zzaf() {
        return (zzb) zza(zze.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjt
    public final /* synthetic */ zzjr zzag() {
        return (zzig) zza(zze.zzf, (Object) null, (Object) null);
    }
}
