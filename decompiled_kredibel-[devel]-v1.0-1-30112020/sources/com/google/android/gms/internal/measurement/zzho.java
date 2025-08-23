package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhq;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
final class zzho<T extends zzhq<T>> {
    private static final zzho zzd = new zzho(true);
    final zzka<T, Object> zza;
    private boolean zzb;
    private boolean zzc;

    private zzho() {
        this.zza = zzka.zza(16);
    }

    private zzho(boolean z) {
        this(zzka.zza(0));
        zzb();
    }

    private zzho(zzka<T, Object> zzkaVar) {
        this.zza = zzkaVar;
        zzb();
    }

    public static <T extends zzhq<T>> zzho<T> zza() {
        return zzd;
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        this.zza.zza();
        this.zzb = true;
    }

    public final boolean zzc() {
        return this.zzb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzho) {
            return this.zza.equals(((zzho) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        if (this.zzc) {
            return new zzim(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> zze() {
        if (this.zzc) {
            return new zzim(this.zza.zze().iterator());
        }
        return this.zza.zze().iterator();
    }

    private final Object zza(T t) {
        Object obj = this.zza.get(t);
        if (!(obj instanceof zzih)) {
            return obj;
        }
        return zzih.zza();
    }

    private final void zzb(T t, Object obj) {
        if (t.zzd()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                zza(t.zzb(), obj2);
            }
            obj = arrayList;
        } else {
            zza(t.zzb(), obj);
        }
        if (obj instanceof zzih) {
            this.zzc = true;
        }
        this.zza.zza((zzka<T, Object>) t, (T) obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zza(com.google.android.gms.internal.measurement.zzle r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.measurement.zzhx.zza(r3)
            int[] r0 = com.google.android.gms.internal.measurement.zzhn.zza
            com.google.android.gms.internal.measurement.zzlh r2 = r2.zza()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L31;
                case 7: goto L28;
                case 8: goto L1f;
                case 9: goto L16;
                default: goto L14;
            }
        L14:
            r0 = 0
            goto L42
        L16:
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzjg
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzih
            if (r2 == 0) goto L14
            goto L42
        L1f:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzia
            if (r2 == 0) goto L14
            goto L42
        L28:
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzgm
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L14
            goto L42
        L31:
            boolean r0 = r3 instanceof java.lang.String
            goto L42
        L34:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L42
        L37:
            boolean r0 = r3 instanceof java.lang.Double
            goto L42
        L3a:
            boolean r0 = r3 instanceof java.lang.Float
            goto L42
        L3d:
            boolean r0 = r3 instanceof java.lang.Long
            goto L42
        L40:
            boolean r0 = r3 instanceof java.lang.Integer
        L42:
            if (r0 == 0) goto L45
            return
        L45:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            goto L4e
        L4d:
            throw r2
        L4e:
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzho.zza(com.google.android.gms.internal.measurement.zzle, java.lang.Object):void");
    }

    public final boolean zzf() {
        for (int i = 0; i < this.zza.zzc(); i++) {
            if (!zza((Map.Entry) this.zza.zzb(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            if (!zza((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static <T extends zzhq<T>> boolean zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == zzlh.MESSAGE) {
            if (key.zzd()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzjg) it.next()).zzbn()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzjg) {
                    if (!((zzjg) value).zzbn()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzih) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzho<T> zzhoVar) {
        for (int i = 0; i < zzhoVar.zza.zzc(); i++) {
            zzb(zzhoVar.zza.zzb(i));
        }
        Iterator it = zzhoVar.zza.zzd().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzjl) {
            return ((zzjl) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        zzjg zzjgVarZzy;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzih) {
            value = zzih.zza();
        }
        if (key.zzd()) {
            Object objZza = zza((zzho<T>) key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zza(it.next()));
            }
            this.zza.zza((zzka<T, Object>) key, (T) objZza);
            return;
        }
        if (key.zzc() == zzlh.MESSAGE) {
            Object objZza2 = zza((zzho<T>) key);
            if (objZza2 == null) {
                this.zza.zza((zzka<T, Object>) key, (T) zza(value));
                return;
            }
            if (objZza2 instanceof zzjl) {
                zzjgVarZzy = key.zza((zzjl) objZza2, (zzjl) value);
            } else {
                zzjgVarZzy = key.zza(((zzjg) objZza2).zzbt(), (zzjg) value).zzy();
            }
            this.zza.zza((zzka<T, Object>) key, (T) zzjgVarZzy);
            return;
        }
        this.zza.zza((zzka<T, Object>) key, (T) zza(value));
    }

    static void zza(zzhf zzhfVar, zzle zzleVar, int i, Object obj) throws IOException {
        if (zzleVar == zzle.zzj) {
            zzjg zzjgVar = (zzjg) obj;
            zzhx.zza(zzjgVar);
            zzhfVar.zza(i, 3);
            zzjgVar.zza(zzhfVar);
            zzhfVar.zza(i, 4);
        }
        zzhfVar.zza(i, zzleVar.zzb());
        switch (zzhn.zzb[zzleVar.ordinal()]) {
            case 1:
                zzhfVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzhfVar.zza(((Float) obj).floatValue());
                break;
            case 3:
                zzhfVar.zza(((Long) obj).longValue());
                break;
            case 4:
                zzhfVar.zza(((Long) obj).longValue());
                break;
            case 5:
                zzhfVar.zza(((Integer) obj).intValue());
                break;
            case 6:
                zzhfVar.zzc(((Long) obj).longValue());
                break;
            case 7:
                zzhfVar.zzd(((Integer) obj).intValue());
                break;
            case 8:
                zzhfVar.zza(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzjg) obj).zza(zzhfVar);
                break;
            case 10:
                zzhfVar.zza((zzjg) obj);
                break;
            case 11:
                if (obj instanceof zzgm) {
                    zzhfVar.zza((zzgm) obj);
                    break;
                } else {
                    zzhfVar.zza((String) obj);
                    break;
                }
            case 12:
                if (obj instanceof zzgm) {
                    zzhfVar.zza((zzgm) obj);
                    break;
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzhfVar.zzb(bArr, 0, bArr.length);
                    break;
                }
            case 13:
                zzhfVar.zzb(((Integer) obj).intValue());
                break;
            case 14:
                zzhfVar.zzd(((Integer) obj).intValue());
                break;
            case 15:
                zzhfVar.zzc(((Long) obj).longValue());
                break;
            case 16:
                zzhfVar.zzc(((Integer) obj).intValue());
                break;
            case 17:
                zzhfVar.zzb(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzia) {
                    zzhfVar.zza(((zzia) obj).zza());
                    break;
                } else {
                    zzhfVar.zza(((Integer) obj).intValue());
                    break;
                }
        }
    }

    public final int zzg() {
        int iZzc = 0;
        for (int i = 0; i < this.zza.zzc(); i++) {
            iZzc += zzc(this.zza.zzb(i));
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            iZzc += zzc((Map.Entry) it.next());
        }
        return iZzc;
    }

    private static int zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() == zzlh.MESSAGE && !key.zzd() && !key.zze()) {
            if (value instanceof zzih) {
                return zzhf.zzb(entry.getKey().zza(), (zzih) value);
            }
            return zzhf.zzb(entry.getKey().zza(), (zzjg) value);
        }
        return zza((zzhq<?>) key, value);
    }

    static int zza(zzle zzleVar, int i, Object obj) {
        int iZze = zzhf.zze(i);
        if (zzleVar == zzle.zzj) {
            zzhx.zza((zzjg) obj);
            iZze <<= 1;
        }
        return iZze + zzb(zzleVar, obj);
    }

    private static int zzb(zzle zzleVar, Object obj) {
        switch (zzhn.zzb[zzleVar.ordinal()]) {
            case 1:
                return zzhf.zzb(((Double) obj).doubleValue());
            case 2:
                return zzhf.zzb(((Float) obj).floatValue());
            case 3:
                return zzhf.zzd(((Long) obj).longValue());
            case 4:
                return zzhf.zze(((Long) obj).longValue());
            case 5:
                return zzhf.zzf(((Integer) obj).intValue());
            case 6:
                return zzhf.zzg(((Long) obj).longValue());
            case 7:
                return zzhf.zzi(((Integer) obj).intValue());
            case 8:
                return zzhf.zzb(((Boolean) obj).booleanValue());
            case 9:
                return zzhf.zzc((zzjg) obj);
            case 10:
                if (obj instanceof zzih) {
                    return zzhf.zza((zzih) obj);
                }
                return zzhf.zzb((zzjg) obj);
            case 11:
                if (obj instanceof zzgm) {
                    return zzhf.zzb((zzgm) obj);
                }
                return zzhf.zzb((String) obj);
            case 12:
                if (obj instanceof zzgm) {
                    return zzhf.zzb((zzgm) obj);
                }
                return zzhf.zzb((byte[]) obj);
            case 13:
                return zzhf.zzg(((Integer) obj).intValue());
            case 14:
                return zzhf.zzj(((Integer) obj).intValue());
            case 15:
                return zzhf.zzh(((Long) obj).longValue());
            case 16:
                return zzhf.zzh(((Integer) obj).intValue());
            case 17:
                return zzhf.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzia) {
                    return zzhf.zzk(((zzia) obj).zza());
                }
                return zzhf.zzk(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zza(zzhq<?> zzhqVar, Object obj) {
        zzle zzleVarZzb = zzhqVar.zzb();
        int iZza = zzhqVar.zza();
        if (zzhqVar.zzd()) {
            int iZza2 = 0;
            if (zzhqVar.zze()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza2 += zzb(zzleVarZzb, it.next());
                }
                return zzhf.zze(iZza) + iZza2 + zzhf.zzl(iZza2);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza2 += zza(zzleVarZzb, iZza, it2.next());
            }
            return iZza2;
        }
        return zza(zzleVarZzb, iZza, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzho zzhoVar = new zzho();
        for (int i = 0; i < this.zza.zzc(); i++) {
            Map.Entry<K, Object> entryZzb = this.zza.zzb(i);
            zzhoVar.zzb((zzho) entryZzb.getKey(), entryZzb.getValue());
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzhoVar.zzb((zzho) entry.getKey(), entry.getValue());
        }
        zzhoVar.zzc = this.zzc;
        return zzhoVar;
    }
}
