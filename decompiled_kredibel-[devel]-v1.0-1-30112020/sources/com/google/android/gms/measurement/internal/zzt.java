package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzcd;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
final class zzt {
    private zzcd.zzc zza;
    private Long zzb;
    private long zzc;
    private final /* synthetic */ zzo zzd;

    private zzt(zzo zzoVar) {
        this.zzd = zzoVar;
    }

    final zzcd.zzc zza(String str, zzcd.zzc zzcVar) {
        String strZzc = zzcVar.zzc();
        List<zzcd.zze> listZza = zzcVar.zza();
        Long l = (Long) this.zzd.f_().zzb(zzcVar, "_eid");
        boolean z = l != null;
        if (z && strZzc.equals("_ep")) {
            strZzc = (String) this.zzd.f_().zzb(zzcVar, "_en");
            if (TextUtils.isEmpty(strZzc)) {
                this.zzd.zzq().zzf().zza("Extra parameter without an event name. eventId", l);
                return null;
            }
            if (this.zza == null || this.zzb == null || l.longValue() != this.zzb.longValue()) {
                Pair<zzcd.zzc, Long> pairZza = this.zzd.zzi().zza(str, l);
                if (pairZza == null || pairZza.first == null) {
                    this.zzd.zzq().zzf().zza("Extra parameter without existing main event. eventName, eventId", strZzc, l);
                    return null;
                }
                this.zza = (zzcd.zzc) pairZza.first;
                this.zzc = ((Long) pairZza.second).longValue();
                this.zzb = (Long) this.zzd.f_().zzb(this.zza, "_eid");
            }
            this.zzc--;
            if (this.zzc <= 0) {
                zzac zzacVarZzi = this.zzd.zzi();
                zzacVarZzi.zzc();
                zzacVarZzi.zzq().zzw().zza("Clearing complex main event info. appId", str);
                try {
                    zzacVarZzi.c_().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e) {
                    zzacVarZzi.zzq().zze().zza("Error clearing complex main event", e);
                }
            } else {
                this.zzd.zzi().zza(str, l, this.zzc, this.zza);
            }
            ArrayList arrayList = new ArrayList();
            for (zzcd.zze zzeVar : this.zza.zza()) {
                this.zzd.f_();
                if (zzkt.zza(zzcVar, zzeVar.zzb()) == null) {
                    arrayList.add(zzeVar);
                }
            }
            if (arrayList.isEmpty()) {
                this.zzd.zzq().zzf().zza("No unique parameters in main event. eventName", strZzc);
            } else {
                arrayList.addAll(listZza);
                listZza = arrayList;
            }
        } else if (z) {
            this.zzb = l;
            this.zza = zzcVar;
            Object objZzb = this.zzd.f_().zzb(zzcVar, "_epc");
            if (objZzb == null) {
                objZzb = 0L;
            }
            this.zzc = ((Long) objZzb).longValue();
            if (this.zzc <= 0) {
                this.zzd.zzq().zzf().zza("Complex event with zero extra param count. eventName", strZzc);
            } else {
                this.zzd.zzi().zza(str, l, this.zzc, zzcVar);
            }
        }
        return (zzcd.zzc) ((com.google.android.gms.internal.measurement.zzhv) zzcVar.zzbo().zza(strZzc).zzc().zza(listZza).zzy());
    }

    /* synthetic */ zzt(zzo zzoVar, zzr zzrVar) {
        this(zzoVar);
    }
}
