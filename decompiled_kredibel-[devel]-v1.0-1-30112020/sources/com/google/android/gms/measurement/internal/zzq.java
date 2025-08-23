package com.google.android.gms.measurement.internal;

import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zzcd;
import com.google.android.gms.internal.measurement.zzms;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
final class zzq {
    private String zza;
    private boolean zzb;
    private zzcd.zzi zzc;
    private BitSet zzd;
    private BitSet zze;
    private Map<Integer, Long> zzf;
    private Map<Integer, List<Long>> zzg;
    private final /* synthetic */ zzo zzh;

    private zzq(zzo zzoVar, String str) {
        this.zzh = zzoVar;
        this.zza = str;
        this.zzb = true;
        this.zzd = new BitSet();
        this.zze = new BitSet();
        this.zzf = new ArrayMap();
        this.zzg = new ArrayMap();
    }

    private zzq(zzo zzoVar, String str, zzcd.zzi zziVar, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map, Map<Integer, Long> map2) {
        this.zzh = zzoVar;
        this.zza = str;
        this.zzd = bitSet;
        this.zze = bitSet2;
        this.zzf = map;
        this.zzg = new ArrayMap();
        if (map2 != null) {
            for (Integer num : map2.keySet()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(map2.get(num));
                this.zzg.put(num, arrayList);
            }
        }
        this.zzb = false;
        this.zzc = zziVar;
    }

    final void zza(zzv zzvVar) {
        int iZza = zzvVar.zza();
        if (zzvVar.zzc != null) {
            this.zze.set(iZza, zzvVar.zzc.booleanValue());
        }
        if (zzvVar.zzd != null) {
            this.zzd.set(iZza, zzvVar.zzd.booleanValue());
        }
        if (zzvVar.zze != null) {
            Long l = this.zzf.get(Integer.valueOf(iZza));
            long jLongValue = zzvVar.zze.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                this.zzf.put(Integer.valueOf(iZza), Long.valueOf(jLongValue));
            }
        }
        if (zzvVar.zzf != null) {
            List<Long> arrayList = this.zzg.get(Integer.valueOf(iZza));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.zzg.put(Integer.valueOf(iZza), arrayList);
            }
            if (zzvVar.zzb()) {
                arrayList.clear();
            }
            if (zzms.zzb() && this.zzh.zzs().zzd(this.zza, zzat.zzbc) && zzvVar.zzc()) {
                arrayList.clear();
            }
            if (zzms.zzb() && this.zzh.zzs().zzd(this.zza, zzat.zzbc)) {
                long jLongValue2 = zzvVar.zzf.longValue() / 1000;
                if (arrayList.contains(Long.valueOf(jLongValue2))) {
                    return;
                }
                arrayList.add(Long.valueOf(jLongValue2));
                return;
            }
            arrayList.add(Long.valueOf(zzvVar.zzf.longValue() / 1000));
        }
    }

    final zzcd.zza zza(int i) {
        ArrayList arrayList;
        List listEmptyList;
        zzcd.zza.C0018zza c0018zzaZzh = zzcd.zza.zzh();
        c0018zzaZzh.zza(i);
        c0018zzaZzh.zza(this.zzb);
        zzcd.zzi zziVar = this.zzc;
        if (zziVar != null) {
            c0018zzaZzh.zza(zziVar);
        }
        zzcd.zzi.zza zzaVarZza = zzcd.zzi.zzi().zzb(zzkt.zza(this.zzd)).zza(zzkt.zza(this.zze));
        Map<Integer, Long> map = this.zzf;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator<Integer> it = this.zzf.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                arrayList2.add((zzcd.zzb) ((com.google.android.gms.internal.measurement.zzhv) zzcd.zzb.zze().zza(iIntValue).zza(this.zzf.get(Integer.valueOf(iIntValue)).longValue()).zzy()));
            }
            arrayList = arrayList2;
        }
        zzaVarZza.zzc(arrayList);
        Map<Integer, List<Long>> map2 = this.zzg;
        if (map2 == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num : this.zzg.keySet()) {
                zzcd.zzj.zza zzaVarZza2 = zzcd.zzj.zze().zza(num.intValue());
                List<Long> list = this.zzg.get(num);
                if (list != null) {
                    Collections.sort(list);
                    zzaVarZza2.zza(list);
                }
                arrayList3.add((zzcd.zzj) ((com.google.android.gms.internal.measurement.zzhv) zzaVarZza2.zzy()));
            }
            listEmptyList = arrayList3;
        }
        zzaVarZza.zzd(listEmptyList);
        c0018zzaZzh.zza(zzaVarZza);
        return (zzcd.zza) ((com.google.android.gms.internal.measurement.zzhv) c0018zzaZzh.zzy());
    }

    /* synthetic */ zzq(zzo zzoVar, String str, zzcd.zzi zziVar, BitSet bitSet, BitSet bitSet2, Map map, Map map2, zzr zzrVar) {
        this(zzoVar, str, zziVar, bitSet, bitSet2, map, map2);
    }

    /* synthetic */ zzq(zzo zzoVar, String str, zzr zzrVar) {
        this(zzoVar, str);
    }
}
