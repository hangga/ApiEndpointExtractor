package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzca;
import com.google.android.gms.internal.measurement.zzcd;
import com.google.android.gms.internal.measurement.zzlj;
import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zzmz;
import com.google.android.gms.internal.measurement.zznq;
import com.google.android.gms.internal.measurement.zznr;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public class zzkp implements zzgw {
    private static volatile zzkp zza;
    private zzfv zzb;
    private zzfa zzc;
    private zzac zzd;
    private zzfh zze;
    private zzkl zzf;
    private zzo zzg;
    private final zzkt zzh;
    private zzil zzi;
    private zzjv zzj;
    private final zzgb zzk;
    private boolean zzl;
    private boolean zzm;
    private long zzn;
    private List<Runnable> zzo;
    private int zzp;
    private int zzq;
    private boolean zzr;
    private boolean zzs;
    private boolean zzt;
    private FileLock zzu;
    private FileChannel zzv;
    private List<Long> zzw;
    private List<Long> zzx;
    private long zzy;
    private final Map<String, zzad> zzz;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    class zza implements zzae {
        zzcd.zzg zza;
        List<Long> zzb;
        List<zzcd.zzc> zzc;
        private long zzd;

        private zza() {
        }

        @Override // com.google.android.gms.measurement.internal.zzae
        public final void zza(zzcd.zzg zzgVar) {
            Preconditions.checkNotNull(zzgVar);
            this.zza = zzgVar;
        }

        @Override // com.google.android.gms.measurement.internal.zzae
        public final boolean zza(long j, zzcd.zzc zzcVar) {
            Preconditions.checkNotNull(zzcVar);
            if (this.zzc == null) {
                this.zzc = new ArrayList();
            }
            if (this.zzb == null) {
                this.zzb = new ArrayList();
            }
            if (this.zzc.size() > 0 && zza(this.zzc.get(0)) != zza(zzcVar)) {
                return false;
            }
            long jZzbp = this.zzd + zzcVar.zzbp();
            if (jZzbp >= Math.max(0, zzat.zzh.zza(null).intValue())) {
                return false;
            }
            this.zzd = jZzbp;
            this.zzc.add(zzcVar);
            this.zzb.add(Long.valueOf(j));
            return this.zzc.size() < Math.max(1, zzat.zzi.zza(null).intValue());
        }

        private static long zza(zzcd.zzc zzcVar) {
            return ((zzcVar.zze() / 1000) / 60) / 60;
        }

        /* synthetic */ zza(zzkp zzkpVar, zzko zzkoVar) {
            this();
        }
    }

    public static zzkp zza(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zza == null) {
            synchronized (zzkp.class) {
                if (zza == null) {
                    zza = new zzkp(new zzku(context));
                }
            }
        }
        return zza;
    }

    private zzkp(zzku zzkuVar) {
        this(zzkuVar, null);
    }

    private zzkp(zzku zzkuVar, zzgb zzgbVar) throws IllegalStateException {
        this.zzl = false;
        Preconditions.checkNotNull(zzkuVar);
        this.zzk = zzgb.zza(zzkuVar.zza, null, null);
        this.zzy = -1L;
        zzkt zzktVar = new zzkt(this);
        zzktVar.zzak();
        this.zzh = zzktVar;
        zzfa zzfaVar = new zzfa(this);
        zzfaVar.zzak();
        this.zzc = zzfaVar;
        zzfv zzfvVar = new zzfv(this);
        zzfvVar.zzak();
        this.zzb = zzfvVar;
        this.zzz = new HashMap();
        this.zzk.zzp().zza(new zzko(this, zzkuVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzku zzkuVar) throws IllegalStateException {
        this.zzk.zzp().zzc();
        zzac zzacVar = new zzac(this);
        zzacVar.zzak();
        this.zzd = zzacVar;
        this.zzk.zza().zza(this.zzb);
        zzjv zzjvVar = new zzjv(this);
        zzjvVar.zzak();
        this.zzj = zzjvVar;
        zzo zzoVar = new zzo(this);
        zzoVar.zzak();
        this.zzg = zzoVar;
        zzil zzilVar = new zzil(this);
        zzilVar.zzak();
        this.zzi = zzilVar;
        zzkl zzklVar = new zzkl(this);
        zzklVar.zzak();
        this.zzf = zzklVar;
        this.zze = new zzfh(this);
        if (this.zzp != this.zzq) {
            this.zzk.zzq().zze().zza("Not all upload components initialized", Integer.valueOf(this.zzp), Integer.valueOf(this.zzq));
        }
        this.zzl = true;
    }

    protected final void zza() throws IllegalStateException {
        this.zzk.zzp().zzc();
        zze().zzu();
        if (this.zzk.zzb().zzc.zza() == 0) {
            this.zzk.zzb().zzc.zza(this.zzk.zzl().currentTimeMillis());
        }
        zzab();
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    public final zzx zzt() {
        return this.zzk.zzt();
    }

    public final zzy zzb() {
        return this.zzk.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    public final zzex zzq() {
        return this.zzk.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    public final zzfu zzp() {
        return this.zzk.zzp();
    }

    public final zzfv zzc() {
        zzb(this.zzb);
        return this.zzb;
    }

    public final zzfa zzd() {
        zzb(this.zzc);
        return this.zzc;
    }

    public final zzac zze() {
        zzb(this.zzd);
        return this.zzd;
    }

    private final zzfh zzv() {
        zzfh zzfhVar = this.zze;
        if (zzfhVar != null) {
            return zzfhVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    private final zzkl zzw() {
        zzb(this.zzf);
        return this.zzf;
    }

    public final zzo zzf() {
        zzb(this.zzg);
        return this.zzg;
    }

    public final zzil zzg() {
        zzb(this.zzi);
        return this.zzi;
    }

    public final zzkt zzh() {
        zzb(this.zzh);
        return this.zzh;
    }

    public final zzjv zzi() {
        return this.zzj;
    }

    public final zzev zzj() {
        return this.zzk.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    public final Context zzm() {
        return this.zzk.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    public final Clock zzl() {
        return this.zzk.zzl();
    }

    public final zzkx zzk() {
        return this.zzk.zzh();
    }

    private final void zzx() {
        this.zzk.zzp().zzc();
    }

    final void zzn() {
        if (!this.zzl) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    private static void zzb(zzkm zzkmVar) {
        if (zzkmVar == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (zzkmVar.zzai()) {
            return;
        }
        String strValueOf = String.valueOf(zzkmVar.getClass());
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 27);
        sb.append("Component not initialized: ");
        sb.append(strValueOf);
        throw new IllegalStateException(sb.toString());
    }

    final void zza(String str, zzad zzadVar) throws IllegalStateException {
        if (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp)) {
            zzx();
            zzn();
            this.zzz.put(str, zzadVar);
            zzac zzacVarZze = zze();
            if (zzmb.zzb() && zzacVarZze.zzs().zza(zzat.zzcp)) {
                Preconditions.checkNotNull(str);
                Preconditions.checkNotNull(zzadVar);
                zzacVarZze.zzc();
                zzacVarZze.zzaj();
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str);
                contentValues.put("consent_state", zzadVar.zza());
                try {
                    if (zzacVarZze.c_().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                        zzacVarZze.zzq().zze().zza("Failed to insert/update consent setting (got -1). appId", zzex.zza(str));
                    }
                } catch (SQLiteException e) {
                    zzacVarZze.zzq().zze().zza("Error storing consent setting. appId, error", zzex.zza(str), e);
                }
            }
        }
    }

    final zzad zza(String str) throws IllegalStateException {
        zzad zzadVarZzj = zzad.zza;
        if (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp)) {
            zzx();
            zzn();
            zzadVarZzj = this.zzz.get(str);
            if (zzadVarZzj == null) {
                zzadVarZzj = zze().zzj(str);
                if (zzadVarZzj == null) {
                    zzadVarZzj = zzad.zza;
                }
                zza(str, zzadVarZzj);
            }
        }
        return zzadVarZzj;
    }

    private final long zzy() {
        long jCurrentTimeMillis = this.zzk.zzl().currentTimeMillis();
        zzfj zzfjVarZzb = this.zzk.zzb();
        zzfjVarZzb.zzaa();
        zzfjVarZzb.zzc();
        long jZza = zzfjVarZzb.zzg.zza();
        if (jZza == 0) {
            jZza = 1 + zzfjVarZzb.zzo().zzg().nextInt(86400000);
            zzfjVarZzb.zzg.zza(jZza);
        }
        return ((((jCurrentTimeMillis + jZza) / 1000) / 60) / 60) / 24;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void zza(com.google.android.gms.measurement.internal.zzar r36, java.lang.String r37) throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.zza(com.google.android.gms.measurement.internal.zzar, java.lang.String):void");
    }

    private final void zzb(zzar zzarVar, zzn zznVar) throws IllegalStateException {
        if (zznr.zzb() && this.zzk.zza().zza(zzat.zzch)) {
            zzfb zzfbVarZza = zzfb.zza(zzarVar);
            this.zzk.zzh().zza(zzfbVarZza.zzb, zze().zzi(zznVar.zza));
            this.zzk.zzh().zza(zzfbVarZza, this.zzk.zza().zza(zznVar.zza));
            zzarVar = zzfbVarZza.zza();
        }
        if (this.zzk.zza().zza(zzat.zzbe) && "_cmp".equals(zzarVar.zza) && "referrer API v2".equals(zzarVar.zzb.zzd("_cis"))) {
            String strZzd = zzarVar.zzb.zzd("gclid");
            if (!TextUtils.isEmpty(strZzd)) {
                zza(new zzkw("_lgclid", zzarVar.zzd, strZzd, "auto"), zznVar);
            }
        }
        zza(zzarVar, zznVar);
    }

    final void zza(zzar zzarVar, zzn zznVar) throws IllegalStateException {
        List<zzw> listZza;
        List<zzw> listZza2;
        List<zzw> listZza3;
        zzar zzarVar2 = zzarVar;
        Preconditions.checkNotNull(zznVar);
        Preconditions.checkNotEmpty(zznVar.zza);
        zzx();
        zzn();
        String str = zznVar.zza;
        long j = zzarVar2.zzd;
        zzh();
        if (zzkt.zza(zzarVar, zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            if (zznVar.zzu != null) {
                if (zznVar.zzu.contains(zzarVar2.zza)) {
                    Bundle bundleZzb = zzarVar2.zzb.zzb();
                    bundleZzb.putLong("ga_safelisted", 1L);
                    zzarVar2 = new zzar(zzarVar2.zza, new zzam(bundleZzb), zzarVar2.zzc, zzarVar2.zzd);
                } else {
                    this.zzk.zzq().zzv().zza("Dropping non-safelisted event. appId, event name, origin", str, zzarVar2.zza, zzarVar2.zzc);
                    return;
                }
            }
            zze().zze();
            try {
                zzac zzacVarZze = zze();
                Preconditions.checkNotEmpty(str);
                zzacVarZze.zzc();
                zzacVarZze.zzaj();
                if (j < 0) {
                    zzacVarZze.zzq().zzh().zza("Invalid time querying timed out conditional properties", zzex.zza(str), Long.valueOf(j));
                    listZza = Collections.emptyList();
                } else {
                    listZza = zzacVarZze.zza("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j)});
                }
                for (zzw zzwVar : listZza) {
                    if (zzwVar != null) {
                        this.zzk.zzq().zzw().zza("User property timed out", zzwVar.zza, this.zzk.zzi().zzc(zzwVar.zzc.zza), zzwVar.zzc.zza());
                        if (zzwVar.zzg != null) {
                            zzc(new zzar(zzwVar.zzg, j), zznVar);
                        }
                        zze().zze(str, zzwVar.zzc.zza);
                    }
                }
                zzac zzacVarZze2 = zze();
                Preconditions.checkNotEmpty(str);
                zzacVarZze2.zzc();
                zzacVarZze2.zzaj();
                if (j < 0) {
                    zzacVarZze2.zzq().zzh().zza("Invalid time querying expired conditional properties", zzex.zza(str), Long.valueOf(j));
                    listZza2 = Collections.emptyList();
                } else {
                    listZza2 = zzacVarZze2.zza("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(listZza2.size());
                for (zzw zzwVar2 : listZza2) {
                    if (zzwVar2 != null) {
                        this.zzk.zzq().zzw().zza("User property expired", zzwVar2.zza, this.zzk.zzi().zzc(zzwVar2.zzc.zza), zzwVar2.zzc.zza());
                        zze().zzb(str, zzwVar2.zzc.zza);
                        if (zzwVar2.zzk != null) {
                            arrayList.add(zzwVar2.zzk);
                        }
                        zze().zze(str, zzwVar2.zzc.zza);
                    }
                }
                ArrayList arrayList2 = arrayList;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    zzc(new zzar((zzar) obj, j), zznVar);
                }
                zzac zzacVarZze3 = zze();
                String str2 = zzarVar2.zza;
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotEmpty(str2);
                zzacVarZze3.zzc();
                zzacVarZze3.zzaj();
                if (j < 0) {
                    zzacVarZze3.zzq().zzh().zza("Invalid time querying triggered conditional properties", zzex.zza(str), zzacVarZze3.zzn().zza(str2), Long.valueOf(j));
                    listZza3 = Collections.emptyList();
                } else {
                    listZza3 = zzacVarZze3.zza("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j)});
                }
                ArrayList arrayList3 = new ArrayList(listZza3.size());
                for (zzw zzwVar3 : listZza3) {
                    if (zzwVar3 != null) {
                        zzkw zzkwVar = zzwVar3.zzc;
                        zzky zzkyVar = new zzky(zzwVar3.zza, zzwVar3.zzb, zzkwVar.zza, j, zzkwVar.zza());
                        if (zze().zza(zzkyVar)) {
                            this.zzk.zzq().zzw().zza("User property triggered", zzwVar3.zza, this.zzk.zzi().zzc(zzkyVar.zzc), zzkyVar.zze);
                        } else {
                            this.zzk.zzq().zze().zza("Too many active user properties, ignoring", zzex.zza(zzwVar3.zza), this.zzk.zzi().zzc(zzkyVar.zzc), zzkyVar.zze);
                        }
                        if (zzwVar3.zzi != null) {
                            arrayList3.add(zzwVar3.zzi);
                        }
                        zzwVar3.zzc = new zzkw(zzkyVar);
                        zzwVar3.zze = true;
                        zze().zza(zzwVar3);
                    }
                }
                zzc(zzarVar2, zznVar);
                ArrayList arrayList4 = arrayList3;
                int size2 = arrayList4.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    zzc(new zzar((zzar) obj2, j), zznVar);
                }
                zze().b_();
            } finally {
                zze().zzg();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x031b A[Catch: all -> 0x0a04, TRY_LEAVE, TryCatch #1 {all -> 0x0a04, blocks: (B:38:0x0135, B:40:0x013e, B:44:0x014f, B:48:0x015d, B:50:0x0167, B:55:0x0173, B:62:0x0185, B:65:0x0191, B:67:0x01a8, B:73:0x01c4, B:75:0x01ce, B:77:0x01dc, B:82:0x020e, B:84:0x0214, B:86:0x0222, B:88:0x022e, B:90:0x0238, B:92:0x0243, B:95:0x024a, B:103:0x02d9, B:105:0x02e3, B:109:0x031b, B:113:0x032d, B:115:0x0341, B:117:0x0351, B:119:0x0362, B:121:0x0394, B:123:0x0399, B:124:0x03b2, B:128:0x03c3, B:130:0x03d7, B:132:0x03dc, B:133:0x03f5, B:137:0x0418, B:141:0x043d, B:142:0x0456, B:145:0x0465, B:148:0x0488, B:149:0x04a4, B:151:0x04ae, B:153:0x04ba, B:155:0x04c0, B:156:0x04cb, B:158:0x04d7, B:159:0x04ee, B:161:0x0515, B:164:0x052e, B:167:0x0572, B:169:0x059a, B:171:0x05d4, B:172:0x05d9, B:174:0x05e1, B:175:0x05e6, B:177:0x05ee, B:178:0x05f3, B:180:0x05fc, B:181:0x0602, B:183:0x060f, B:184:0x0614, B:186:0x061a, B:188:0x0628, B:190:0x0640, B:191:0x0647, B:193:0x064d, B:195:0x065d, B:197:0x0667, B:199:0x066f, B:200:0x0674, B:202:0x067e, B:204:0x0688, B:206:0x0690, B:212:0x06ad, B:214:0x06b5, B:215:0x06ba, B:217:0x06c9, B:218:0x06cc, B:220:0x06e2, B:222:0x06f0, B:248:0x079e, B:250:0x07e6, B:251:0x07eb, B:253:0x07f3, B:255:0x07f9, B:257:0x0807, B:259:0x080e, B:261:0x0814, B:258:0x080b, B:262:0x0819, B:264:0x0825, B:266:0x0834, B:268:0x0842, B:270:0x0851, B:272:0x0861, B:274:0x086f, B:277:0x0880, B:279:0x08b5, B:280:0x08ba, B:276:0x0875, B:269:0x084a, B:281:0x08c6, B:283:0x08cc, B:285:0x08da, B:290:0x08f1, B:292:0x08fb, B:293:0x0902, B:294:0x090d, B:296:0x0913, B:298:0x0944, B:299:0x0954, B:301:0x095c, B:302:0x0962, B:304:0x0968, B:313:0x09af, B:315:0x09b5, B:318:0x09d1, B:307:0x0975, B:309:0x099a, B:317:0x09b9, B:287:0x08e0, B:289:0x08ea, B:224:0x06f6, B:226:0x0700, B:228:0x070a, B:230:0x070e, B:232:0x0719, B:233:0x0726, B:235:0x0738, B:237:0x073c, B:239:0x0742, B:241:0x0752, B:243:0x0764, B:247:0x079b, B:244:0x077e, B:246:0x0784, B:207:0x0696, B:209:0x06a0, B:211:0x06a8, B:168:0x058c, B:96:0x0274, B:97:0x0292, B:102:0x02c0, B:101:0x02af, B:89:0x0233, B:80:0x01e6, B:81:0x0204), top: B:327:0x0135, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x09b5 A[Catch: all -> 0x0a04, TryCatch #1 {all -> 0x0a04, blocks: (B:38:0x0135, B:40:0x013e, B:44:0x014f, B:48:0x015d, B:50:0x0167, B:55:0x0173, B:62:0x0185, B:65:0x0191, B:67:0x01a8, B:73:0x01c4, B:75:0x01ce, B:77:0x01dc, B:82:0x020e, B:84:0x0214, B:86:0x0222, B:88:0x022e, B:90:0x0238, B:92:0x0243, B:95:0x024a, B:103:0x02d9, B:105:0x02e3, B:109:0x031b, B:113:0x032d, B:115:0x0341, B:117:0x0351, B:119:0x0362, B:121:0x0394, B:123:0x0399, B:124:0x03b2, B:128:0x03c3, B:130:0x03d7, B:132:0x03dc, B:133:0x03f5, B:137:0x0418, B:141:0x043d, B:142:0x0456, B:145:0x0465, B:148:0x0488, B:149:0x04a4, B:151:0x04ae, B:153:0x04ba, B:155:0x04c0, B:156:0x04cb, B:158:0x04d7, B:159:0x04ee, B:161:0x0515, B:164:0x052e, B:167:0x0572, B:169:0x059a, B:171:0x05d4, B:172:0x05d9, B:174:0x05e1, B:175:0x05e6, B:177:0x05ee, B:178:0x05f3, B:180:0x05fc, B:181:0x0602, B:183:0x060f, B:184:0x0614, B:186:0x061a, B:188:0x0628, B:190:0x0640, B:191:0x0647, B:193:0x064d, B:195:0x065d, B:197:0x0667, B:199:0x066f, B:200:0x0674, B:202:0x067e, B:204:0x0688, B:206:0x0690, B:212:0x06ad, B:214:0x06b5, B:215:0x06ba, B:217:0x06c9, B:218:0x06cc, B:220:0x06e2, B:222:0x06f0, B:248:0x079e, B:250:0x07e6, B:251:0x07eb, B:253:0x07f3, B:255:0x07f9, B:257:0x0807, B:259:0x080e, B:261:0x0814, B:258:0x080b, B:262:0x0819, B:264:0x0825, B:266:0x0834, B:268:0x0842, B:270:0x0851, B:272:0x0861, B:274:0x086f, B:277:0x0880, B:279:0x08b5, B:280:0x08ba, B:276:0x0875, B:269:0x084a, B:281:0x08c6, B:283:0x08cc, B:285:0x08da, B:290:0x08f1, B:292:0x08fb, B:293:0x0902, B:294:0x090d, B:296:0x0913, B:298:0x0944, B:299:0x0954, B:301:0x095c, B:302:0x0962, B:304:0x0968, B:313:0x09af, B:315:0x09b5, B:318:0x09d1, B:307:0x0975, B:309:0x099a, B:317:0x09b9, B:287:0x08e0, B:289:0x08ea, B:224:0x06f6, B:226:0x0700, B:228:0x070a, B:230:0x070e, B:232:0x0719, B:233:0x0726, B:235:0x0738, B:237:0x073c, B:239:0x0742, B:241:0x0752, B:243:0x0764, B:247:0x079b, B:244:0x077e, B:246:0x0784, B:207:0x0696, B:209:0x06a0, B:211:0x06a8, B:168:0x058c, B:96:0x0274, B:97:0x0292, B:102:0x02c0, B:101:0x02af, B:89:0x0233, B:80:0x01e6, B:81:0x0204), top: B:327:0x0135, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzc(com.google.android.gms.measurement.internal.zzar r27, com.google.android.gms.measurement.internal.zzn r28) throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 2576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.zzc(com.google.android.gms.measurement.internal.zzar, com.google.android.gms.measurement.internal.zzn):void");
    }

    private final String zza(zzad zzadVar) {
        if (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp) && !zzadVar.zze()) {
            return null;
        }
        return zzz();
    }

    @Deprecated
    private final String zzz() {
        byte[] bArr = new byte[16];
        this.zzk.zzh().zzg().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final void zzo() {
        zzf zzfVarZzb;
        String strZzad;
        zzx();
        zzn();
        this.zzt = true;
        try {
            Boolean boolZzaf = this.zzk.zzv().zzaf();
            if (boolZzaf == null) {
                this.zzk.zzq().zzh().zza("Upload data called on the client side before use of service was decided");
                return;
            }
            if (boolZzaf.booleanValue()) {
                this.zzk.zzq().zze().zza("Upload called in the client side when service should be used");
                return;
            }
            if (this.zzn > 0) {
                zzab();
                return;
            }
            zzx();
            if (this.zzw != null) {
                this.zzk.zzq().zzw().zza("Uploading requested multiple times");
                return;
            }
            if (!zzd().zze()) {
                this.zzk.zzq().zzw().zza("Network not connected, ignoring upload request");
                zzab();
                return;
            }
            long jCurrentTimeMillis = this.zzk.zzl().currentTimeMillis();
            int iZzb = this.zzk.zza().zzb(null, zzat.zzap);
            long jZzj = jCurrentTimeMillis - zzy.zzj();
            for (int i = 0; i < iZzb && zza((String) null, jZzj); i++) {
            }
            long jZza = this.zzk.zzb().zzc.zza();
            if (jZza != 0) {
                this.zzk.zzq().zzv().zza("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jCurrentTimeMillis - jZza)));
            }
            String strD_ = zze().d_();
            if (!TextUtils.isEmpty(strD_)) {
                if (this.zzy == -1) {
                    this.zzy = zze().zzz();
                }
                List<Pair<zzcd.zzg, Long>> listZza = zze().zza(strD_, this.zzk.zza().zzb(strD_, zzat.zzf), Math.max(0, this.zzk.zza().zzb(strD_, zzat.zzg)));
                if (!listZza.isEmpty()) {
                    if (!zzmb.zzb() || !this.zzk.zza().zza(zzat.zzcp) || zza(strD_).zzc()) {
                        Iterator<Pair<zzcd.zzg, Long>> it = listZza.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                strZzad = null;
                                break;
                            }
                            zzcd.zzg zzgVar = (zzcd.zzg) it.next().first;
                            if (!TextUtils.isEmpty(zzgVar.zzad())) {
                                strZzad = zzgVar.zzad();
                                break;
                            }
                        }
                        if (strZzad != null) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= listZza.size()) {
                                    break;
                                }
                                zzcd.zzg zzgVar2 = (zzcd.zzg) listZza.get(i2).first;
                                if (!TextUtils.isEmpty(zzgVar2.zzad()) && !zzgVar2.zzad().equals(strZzad)) {
                                    listZza = listZza.subList(0, i2);
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    zzcd.zzf.zza zzaVarZzb = zzcd.zzf.zzb();
                    int size = listZza.size();
                    ArrayList arrayList = new ArrayList(listZza.size());
                    boolean z = this.zzk.zza().zzh(strD_) && !(zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp) && !zza(strD_).zzc());
                    boolean z2 = (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp) && !zza(strD_).zzc()) ? false : true;
                    boolean z3 = (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp) && !zza(strD_).zze()) ? false : true;
                    int i3 = 0;
                    while (i3 < size) {
                        zzcd.zzg.zza zzaVarZzbo = ((zzcd.zzg) listZza.get(i3).first).zzbo();
                        arrayList.add((Long) listZza.get(i3).second);
                        ArrayList arrayList2 = arrayList;
                        zzaVarZzbo.zzg(31049L).zza(jCurrentTimeMillis).zzb(false);
                        if (!z) {
                            zzaVarZzbo.zzr();
                        }
                        if (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp)) {
                            if (!z2) {
                                zzaVarZzbo.zzk();
                                zzaVarZzbo.zzl();
                            }
                            if (!z3) {
                                zzaVarZzbo.zzm();
                            }
                        }
                        if (this.zzk.zza().zze(strD_, zzat.zzax)) {
                            zzaVarZzbo.zzl(zzh().zza(((zzcd.zzg) ((com.google.android.gms.internal.measurement.zzhv) zzaVarZzbo.zzy())).zzbk()));
                        }
                        zzaVarZzb.zza(zzaVarZzbo);
                        i3++;
                        arrayList = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList;
                    String strZza = this.zzk.zzq().zza(2) ? zzh().zza((zzcd.zzf) ((com.google.android.gms.internal.measurement.zzhv) zzaVarZzb.zzy())) : null;
                    zzh();
                    byte[] bArrZzbk = ((zzcd.zzf) ((com.google.android.gms.internal.measurement.zzhv) zzaVarZzb.zzy())).zzbk();
                    String strZza2 = zzat.zzp.zza(null);
                    try {
                        URL url = new URL(strZza2);
                        Preconditions.checkArgument(!arrayList3.isEmpty());
                        if (this.zzw != null) {
                            this.zzk.zzq().zze().zza("Set uploading progress before finishing the previous upload");
                        } else {
                            this.zzw = new ArrayList(arrayList3);
                        }
                        this.zzk.zzb().zzd.zza(jCurrentTimeMillis);
                        this.zzk.zzq().zzw().zza("Uploading data. app, uncompressed size, data", size > 0 ? zzaVarZzb.zza(0).zzx() : "?", Integer.valueOf(bArrZzbk.length), strZza);
                        this.zzs = true;
                        zzfa zzfaVarZzd = zzd();
                        zzkr zzkrVar = new zzkr(this, strD_);
                        zzfaVarZzd.zzc();
                        zzfaVarZzd.zzaj();
                        Preconditions.checkNotNull(url);
                        Preconditions.checkNotNull(bArrZzbk);
                        Preconditions.checkNotNull(zzkrVar);
                        zzfaVarZzd.zzp().zzc(new zzfe(zzfaVarZzd, strD_, url, bArrZzbk, null, zzkrVar));
                    } catch (MalformedURLException unused) {
                        this.zzk.zzq().zze().zza("Failed to parse upload URL. Not uploading. appId", zzex.zza(strD_), strZza2);
                    }
                }
            } else {
                this.zzy = -1L;
                String strZza3 = zze().zza(jCurrentTimeMillis - zzy.zzj());
                if (!TextUtils.isEmpty(strZza3) && (zzfVarZzb = zze().zzb(strZza3)) != null) {
                    zza(zzfVarZzb);
                }
            }
        } finally {
            this.zzt = false;
            zzac();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x026a A[Catch: all -> 0x1003, TRY_ENTER, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0271 A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x027f A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0643 A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x071e A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x08a9 A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x08b9 A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x08d3 A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:337:0x095d A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0c5e A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0c71  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0c74 A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0c9b A[Catch: all -> 0x1003, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011e A[Catch: SQLiteException -> 0x0245, all -> 0x0ffb, TRY_LEAVE, TryCatch #12 {SQLiteException -> 0x0245, blocks: (B:49:0x00f6, B:51:0x011e, B:55:0x0136, B:56:0x013a, B:57:0x014c, B:59:0x0152, B:60:0x0163, B:62:0x016f, B:64:0x0191, B:63:0x0184, B:92:0x022e), top: B:582:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0feb A[Catch: all -> 0x1003, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x1003, blocks: (B:3:0x000b, B:26:0x008a, B:107:0x026d, B:109:0x0271, B:115:0x027f, B:116:0x02a9, B:119:0x02bb, B:122:0x02e3, B:124:0x031c, B:130:0x0332, B:132:0x033c, B:327:0x0922, B:134:0x0365, B:136:0x036d, B:138:0x0381, B:140:0x0391, B:143:0x03b3, B:145:0x03b9, B:147:0x03c9, B:149:0x03d7, B:151:0x03e7, B:152:0x03f6, B:153:0x03f9, B:156:0x040f, B:185:0x046b, B:188:0x0475, B:190:0x0483, B:194:0x04d2, B:191:0x04a4, B:193:0x04b4, B:198:0x04df, B:200:0x050f, B:201:0x053d, B:203:0x0570, B:205:0x0576, B:208:0x0582, B:210:0x05b7, B:211:0x05d4, B:213:0x05da, B:215:0x05e8, B:219:0x05fd, B:216:0x05f2, B:222:0x0604, B:224:0x060a, B:225:0x0628, B:227:0x0643, B:228:0x064f, B:230:0x0655, B:236:0x067c, B:233:0x0669, B:239:0x0682, B:241:0x068e, B:243:0x069a, B:259:0x06eb, B:262:0x070a, B:264:0x071e, B:266:0x0728, B:269:0x073d, B:271:0x0750, B:273:0x075e, B:317:0x08a9, B:319:0x08b3, B:321:0x08b9, B:322:0x08d3, B:324:0x08e7, B:325:0x0901, B:326:0x0909, B:278:0x0773, B:280:0x077f, B:283:0x0794, B:285:0x07a7, B:287:0x07b5, B:290:0x07c7, B:292:0x07df, B:294:0x07eb, B:297:0x07fe, B:299:0x0812, B:301:0x085d, B:303:0x0864, B:305:0x086a, B:307:0x0875, B:309:0x087c, B:311:0x0882, B:313:0x088d, B:314:0x089e, B:247:0x06bd, B:251:0x06d1, B:253:0x06d7, B:256:0x06e2, B:163:0x042f, B:166:0x0439, B:169:0x0443, B:332:0x093c, B:334:0x094a, B:336:0x0955, B:347:0x0987, B:337:0x095d, B:339:0x0966, B:341:0x096c, B:344:0x0978, B:346:0x0982, B:349:0x098c, B:350:0x0998, B:352:0x099e, B:357:0x09b5, B:358:0x09c2, B:363:0x09cf, B:367:0x09f8, B:369:0x0a17, B:371:0x0a25, B:373:0x0a2b, B:375:0x0a35, B:376:0x0a67, B:378:0x0a6d, B:380:0x0a7d, B:384:0x0a88, B:381:0x0a82, B:385:0x0a8b, B:386:0x0a9a, B:388:0x0aa0, B:390:0x0ab0, B:391:0x0ab7, B:393:0x0ac3, B:394:0x0aca, B:395:0x0acd, B:397:0x0ad3, B:399:0x0ae5, B:400:0x0ae8, B:402:0x0b25, B:403:0x0b3a, B:405:0x0b40, B:407:0x0b58, B:409:0x0b74, B:410:0x0b85, B:412:0x0b89, B:414:0x0b95, B:415:0x0ba0, B:417:0x0ba4, B:419:0x0bac, B:420:0x0bbb, B:421:0x0bc6, B:495:0x0e21, B:423:0x0bd0, B:427:0x0c04, B:428:0x0c0c, B:430:0x0c12, B:432:0x0c24, B:434:0x0c28, B:448:0x0c5e, B:451:0x0c74, B:452:0x0c9b, B:454:0x0ca7, B:456:0x0cbd, B:458:0x0cff, B:462:0x0d18, B:464:0x0d1f, B:466:0x0d30, B:468:0x0d34, B:470:0x0d38, B:472:0x0d3c, B:473:0x0d48, B:474:0x0d4d, B:476:0x0d53, B:478:0x0d76, B:479:0x0d7f, B:494:0x0e1e, B:480:0x0d94, B:482:0x0d9c, B:486:0x0dbc, B:488:0x0dea, B:489:0x0df8, B:490:0x0e08, B:492:0x0e0e, B:483:0x0da6, B:436:0x0c36, B:438:0x0c3a, B:440:0x0c44, B:442:0x0c48, B:496:0x0e29, B:498:0x0e36, B:499:0x0e3d, B:500:0x0e45, B:502:0x0e4b, B:504:0x0e62, B:506:0x0e74, B:526:0x0ee9, B:528:0x0eef, B:530:0x0eff, B:533:0x0f06, B:538:0x0f39, B:534:0x0f0e, B:536:0x0f1a, B:537:0x0f20, B:539:0x0f4a, B:540:0x0f61, B:543:0x0f69, B:544:0x0f6e, B:545:0x0f7e, B:547:0x0f98, B:548:0x0fb1, B:549:0x0fb9, B:554:0x0fdb, B:553:0x0fca, B:507:0x0e8e, B:509:0x0e94, B:511:0x0e9e, B:513:0x0ea5, B:519:0x0eb5, B:521:0x0ebc, B:523:0x0edb, B:525:0x0ee2, B:524:0x0edf, B:520:0x0eb9, B:512:0x0ea2, B:364:0x09d4, B:366:0x09dc, B:557:0x0feb, B:53:0x0131, B:69:0x01c6, B:76:0x01fe, B:84:0x021e, B:563:0x0fff, B:564:0x1002, B:106:0x026a, B:94:0x0241, B:45:0x00e7, B:56:0x013a), top: B:570:0x000b, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0136 A[Catch: SQLiteException -> 0x0245, all -> 0x0ffb, TRY_ENTER, TRY_LEAVE, TryCatch #12 {SQLiteException -> 0x0245, blocks: (B:49:0x00f6, B:51:0x011e, B:55:0x0136, B:56:0x013a, B:57:0x014c, B:59:0x0152, B:60:0x0163, B:62:0x016f, B:64:0x0191, B:63:0x0184, B:92:0x022e), top: B:582:0x00f6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean zza(java.lang.String r44, long r45) {
        /*
            Method dump skipped, instructions count: 4111
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.zza(java.lang.String, long):boolean");
    }

    private final void zza(zzcd.zzg.zza zzaVar, long j, boolean z) throws IllegalStateException {
        zzky zzkyVar;
        String str = z ? "_se" : "_lte";
        zzky zzkyVarZzc = zze().zzc(zzaVar.zzj(), str);
        if (zzkyVarZzc == null || zzkyVarZzc.zze == null) {
            zzkyVar = new zzky(zzaVar.zzj(), "auto", str, this.zzk.zzl().currentTimeMillis(), Long.valueOf(j));
        } else {
            zzkyVar = new zzky(zzaVar.zzj(), "auto", str, this.zzk.zzl().currentTimeMillis(), Long.valueOf(((Long) zzkyVarZzc.zze).longValue() + j));
        }
        zzcd.zzk zzkVar = (zzcd.zzk) ((com.google.android.gms.internal.measurement.zzhv) zzcd.zzk.zzj().zza(str).zza(this.zzk.zzl().currentTimeMillis()).zzb(((Long) zzkyVar.zze).longValue()).zzy());
        boolean z2 = false;
        int iZza = zzkt.zza(zzaVar, str);
        if (iZza >= 0) {
            zzaVar.zza(iZza, zzkVar);
            z2 = true;
        }
        if (!z2) {
            zzaVar.zza(zzkVar);
        }
        if (j > 0) {
            zze().zza(zzkyVar);
            this.zzk.zzq().zzw().zza("Updated engagement user property. scope, value", z ? "session-scoped" : "lifetime", zzkyVar.zze);
        }
    }

    private final boolean zza(zzcd.zzc.zza zzaVar, zzcd.zzc.zza zzaVar2) {
        Preconditions.checkArgument("_e".equals(zzaVar.zzd()));
        zzh();
        zzcd.zze zzeVarZza = zzkt.zza((zzcd.zzc) ((com.google.android.gms.internal.measurement.zzhv) zzaVar.zzy()), "_sc");
        String strZzd = zzeVarZza == null ? null : zzeVarZza.zzd();
        zzh();
        zzcd.zze zzeVarZza2 = zzkt.zza((zzcd.zzc) ((com.google.android.gms.internal.measurement.zzhv) zzaVar2.zzy()), "_pc");
        String strZzd2 = zzeVarZza2 != null ? zzeVarZza2.zzd() : null;
        if (strZzd2 == null || !strZzd2.equals(strZzd)) {
            return false;
        }
        zzb(zzaVar, zzaVar2);
        return true;
    }

    private final void zzb(zzcd.zzc.zza zzaVar, zzcd.zzc.zza zzaVar2) {
        Preconditions.checkArgument("_e".equals(zzaVar.zzd()));
        zzh();
        zzcd.zze zzeVarZza = zzkt.zza((zzcd.zzc) ((com.google.android.gms.internal.measurement.zzhv) zzaVar.zzy()), "_et");
        if (!zzeVarZza.zze() || zzeVarZza.zzf() <= 0) {
            return;
        }
        long jZzf = zzeVarZza.zzf();
        zzh();
        zzcd.zze zzeVarZza2 = zzkt.zza((zzcd.zzc) ((com.google.android.gms.internal.measurement.zzhv) zzaVar2.zzy()), "_et");
        if (zzeVarZza2 != null && zzeVarZza2.zzf() > 0) {
            jZzf += zzeVarZza2.zzf();
        }
        zzh().zza(zzaVar2, "_et", Long.valueOf(jZzf));
        zzh().zza(zzaVar, "_fr", (Object) 1L);
    }

    private static void zza(zzcd.zzc.zza zzaVar, String str) {
        List<zzcd.zze> listZza = zzaVar.zza();
        for (int i = 0; i < listZza.size(); i++) {
            if (str.equals(listZza.get(i).zzb())) {
                zzaVar.zzb(i);
                return;
            }
        }
    }

    private static void zza(zzcd.zzc.zza zzaVar, int i, String str) {
        List<zzcd.zze> listZza = zzaVar.zza();
        for (int i2 = 0; i2 < listZza.size(); i2++) {
            if ("_err".equals(listZza.get(i2).zzb())) {
                return;
            }
        }
        zzaVar.zza((zzcd.zze) ((com.google.android.gms.internal.measurement.zzhv) zzcd.zze.zzm().zza("_err").zza(Long.valueOf(i).longValue()).zzy())).zza((zzcd.zze) ((com.google.android.gms.internal.measurement.zzhv) zzcd.zze.zzm().zza("_ev").zzb(str).zzy()));
    }

    final void zza(int i, Throwable th, byte[] bArr, String str) throws IllegalStateException {
        zzac zzacVarZze;
        long jLongValue;
        zzx();
        zzn();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                this.zzs = false;
                zzac();
            }
        }
        List<Long> list = this.zzw;
        this.zzw = null;
        boolean z = true;
        if ((i == 200 || i == 204) && th == null) {
            try {
                this.zzk.zzb().zzc.zza(this.zzk.zzl().currentTimeMillis());
                this.zzk.zzb().zzd.zza(0L);
                zzab();
                this.zzk.zzq().zzw().zza("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                zze().zze();
                try {
                    for (Long l : list) {
                        try {
                            zzacVarZze = zze();
                            jLongValue = l.longValue();
                            zzacVarZze.zzc();
                            zzacVarZze.zzaj();
                            try {
                            } catch (SQLiteException e) {
                                zzacVarZze.zzq().zze().zza("Failed to delete a bundle in a queue table", e);
                                throw e;
                            }
                        } catch (SQLiteException e2) {
                            if (this.zzx == null || !this.zzx.contains(l)) {
                                throw e2;
                            }
                        }
                        if (zzacVarZze.c_().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) != 1) {
                            throw new SQLiteException("Deleted fewer rows from queue than expected");
                        }
                    }
                    zze().b_();
                    zze().zzg();
                    this.zzx = null;
                    if (zzd().zze() && zzaa()) {
                        zzo();
                    } else {
                        this.zzy = -1L;
                        zzab();
                    }
                    this.zzn = 0L;
                } catch (Throwable th2) {
                    zze().zzg();
                    throw th2;
                }
            } catch (SQLiteException e3) {
                this.zzk.zzq().zze().zza("Database error while trying to delete uploaded bundles", e3);
                this.zzn = this.zzk.zzl().elapsedRealtime();
                this.zzk.zzq().zzw().zza("Disable upload, time", Long.valueOf(this.zzn));
            }
        } else {
            this.zzk.zzq().zzw().zza("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            this.zzk.zzb().zzd.zza(this.zzk.zzl().currentTimeMillis());
            if (i != 503 && i != 429) {
                z = false;
            }
            if (z) {
                this.zzk.zzb().zze.zza(this.zzk.zzl().currentTimeMillis());
            }
            zze().zza(list);
            zzab();
        }
    }

    private final boolean zzaa() {
        zzx();
        zzn();
        return zze().zzx() || !TextUtils.isEmpty(zze().d_());
    }

    private final void zza(zzf zzfVar) throws IllegalStateException {
        ArrayMap arrayMap;
        zzx();
        if (zznq.zzb() && this.zzk.zza().zze(zzfVar.zzc(), zzat.zzbj)) {
            if (TextUtils.isEmpty(zzfVar.zze()) && TextUtils.isEmpty(zzfVar.zzg()) && TextUtils.isEmpty(zzfVar.zzf())) {
                zza(zzfVar.zzc(), 204, null, null, null);
                return;
            }
        } else if (TextUtils.isEmpty(zzfVar.zze()) && TextUtils.isEmpty(zzfVar.zzf())) {
            zza(zzfVar.zzc(), 204, null, null, null);
            return;
        }
        String strZza = this.zzk.zza().zza(zzfVar);
        try {
            URL url = new URL(strZza);
            this.zzk.zzq().zzw().zza("Fetching remote configuration", zzfVar.zzc());
            zzca.zzb zzbVarZza = zzc().zza(zzfVar.zzc());
            String strZzb = zzc().zzb(zzfVar.zzc());
            if (zzbVarZza == null || TextUtils.isEmpty(strZzb)) {
                arrayMap = null;
            } else {
                ArrayMap arrayMap2 = new ArrayMap();
                arrayMap2.put("If-Modified-Since", strZzb);
                arrayMap = arrayMap2;
            }
            this.zzr = true;
            zzfa zzfaVarZzd = zzd();
            String strZzc = zzfVar.zzc();
            zzkq zzkqVar = new zzkq(this);
            zzfaVarZzd.zzc();
            zzfaVarZzd.zzaj();
            Preconditions.checkNotNull(url);
            Preconditions.checkNotNull(zzkqVar);
            zzfaVarZzd.zzp().zzc(new zzfe(zzfaVarZzd, strZzc, url, null, arrayMap, zzkqVar));
        } catch (MalformedURLException unused) {
            this.zzk.zzq().zze().zza("Failed to parse config URL. Not fetching. appId", zzex.zza(zzfVar.zzc()), strZza);
        }
    }

    final void zza(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) throws IllegalStateException {
        zzx();
        zzn();
        Preconditions.checkNotEmpty(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                this.zzr = false;
                zzac();
            }
        }
        this.zzk.zzq().zzw().zza("onConfigFetched. Response size", Integer.valueOf(bArr.length));
        zze().zze();
        try {
            zzf zzfVarZzb = zze().zzb(str);
            boolean z = true;
            boolean z2 = (i == 200 || i == 204 || i == 304) && th == null;
            if (zzfVarZzb == null) {
                this.zzk.zzq().zzh().zza("App does not exist in onConfigFetched. appId", zzex.zza(str));
            } else if (z2 || i == 404) {
                List<String> list = map != null ? map.get("Last-Modified") : null;
                String str2 = (list == null || list.size() <= 0) ? null : list.get(0);
                if (i == 404 || i == 304) {
                    if (zzc().zza(str) == null && !zzc().zza(str, null, null)) {
                        return;
                    }
                } else if (!zzc().zza(str, bArr, str2)) {
                    return;
                }
                zzfVarZzb.zzh(this.zzk.zzl().currentTimeMillis());
                zze().zza(zzfVarZzb);
                if (i == 404) {
                    this.zzk.zzq().zzj().zza("Config not found. Using empty config. appId", str);
                } else {
                    this.zzk.zzq().zzw().zza("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                }
                if (zzd().zze() && zzaa()) {
                    zzo();
                } else {
                    zzab();
                }
            } else {
                zzfVarZzb.zzi(this.zzk.zzl().currentTimeMillis());
                zze().zza(zzfVarZzb);
                this.zzk.zzq().zzw().zza("Fetching config failed. code, error", Integer.valueOf(i), th);
                zzc().zzc(str);
                this.zzk.zzb().zzd.zza(this.zzk.zzl().currentTimeMillis());
                if (i != 503 && i != 429) {
                    z = false;
                }
                if (z) {
                    this.zzk.zzb().zze.zza(this.zzk.zzl().currentTimeMillis());
                }
                zzab();
            }
            zze().b_();
        } finally {
            zze().zzg();
        }
    }

    private final void zzab() throws IllegalStateException {
        long jMax;
        long jMax2;
        zzx();
        zzn();
        if (this.zzn > 0) {
            long jAbs = 3600000 - Math.abs(this.zzk.zzl().elapsedRealtime() - this.zzn);
            if (jAbs > 0) {
                this.zzk.zzq().zzw().zza("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                zzv().zzb();
                zzw().zze();
                return;
            }
            this.zzn = 0L;
        }
        if (!this.zzk.zzaf() || !zzaa()) {
            this.zzk.zzq().zzw().zza("Nothing to upload or uploading impossible");
            zzv().zzb();
            zzw().zze();
            return;
        }
        long jCurrentTimeMillis = this.zzk.zzl().currentTimeMillis();
        long jMax3 = Math.max(0L, zzat.zzz.zza(null).longValue());
        boolean z = zze().zzy() || zze().e_();
        if (z) {
            String strZzu = this.zzk.zza().zzu();
            if (!TextUtils.isEmpty(strZzu) && !".none.".equals(strZzu)) {
                jMax = Math.max(0L, zzat.zzu.zza(null).longValue());
            } else {
                jMax = Math.max(0L, zzat.zzt.zza(null).longValue());
            }
        } else {
            jMax = Math.max(0L, zzat.zzs.zza(null).longValue());
        }
        long jZza = this.zzk.zzb().zzc.zza();
        long jZza2 = this.zzk.zzb().zzd.zza();
        long j = jMax;
        long jMax4 = Math.max(zze().zzv(), zze().zzw());
        if (jMax4 == 0) {
            jMax2 = 0;
        } else {
            long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
            long jAbs3 = jCurrentTimeMillis - Math.abs(jZza - jCurrentTimeMillis);
            long jAbs4 = jCurrentTimeMillis - Math.abs(jZza2 - jCurrentTimeMillis);
            long jMax5 = Math.max(jAbs3, jAbs4);
            long jMin = jAbs2 + jMax3;
            if (z && jMax5 > 0) {
                jMin = Math.min(jAbs2, jMax5) + j;
            }
            jMax2 = !zzh().zza(jMax5, j) ? jMax5 + j : jMin;
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                for (int i = 0; i < Math.min(20, Math.max(0, zzat.zzab.zza(null).intValue())); i++) {
                    jMax2 += Math.max(0L, zzat.zzaa.zza(null).longValue()) * (1 << i);
                    if (jMax2 > jAbs4) {
                        break;
                    }
                }
                jMax2 = 0;
            }
        }
        if (jMax2 == 0) {
            this.zzk.zzq().zzw().zza("Next upload time is 0");
            zzv().zzb();
            zzw().zze();
            return;
        }
        if (!zzd().zze()) {
            this.zzk.zzq().zzw().zza("No network");
            zzv().zza();
            zzw().zze();
            return;
        }
        long jZza3 = this.zzk.zzb().zze.zza();
        long jMax6 = Math.max(0L, zzat.zzq.zza(null).longValue());
        if (!zzh().zza(jZza3, jMax6)) {
            jMax2 = Math.max(jMax2, jZza3 + jMax6);
        }
        zzv().zzb();
        long jCurrentTimeMillis2 = jMax2 - this.zzk.zzl().currentTimeMillis();
        if (jCurrentTimeMillis2 <= 0) {
            jCurrentTimeMillis2 = Math.max(0L, zzat.zzv.zza(null).longValue());
            this.zzk.zzb().zzc.zza(this.zzk.zzl().currentTimeMillis());
        }
        this.zzk.zzq().zzw().zza("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis2));
        zzw().zza(jCurrentTimeMillis2);
    }

    final void zza(Runnable runnable) {
        zzx();
        if (this.zzo == null) {
            this.zzo = new ArrayList();
        }
        this.zzo.add(runnable);
    }

    private final void zzac() throws IllegalStateException {
        zzx();
        if (this.zzr || this.zzs || this.zzt) {
            this.zzk.zzq().zzw().zza("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzr), Boolean.valueOf(this.zzs), Boolean.valueOf(this.zzt));
            return;
        }
        this.zzk.zzq().zzw().zza("Stopping uploading service(s)");
        List<Runnable> list = this.zzo;
        if (list == null) {
            return;
        }
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.zzo.clear();
    }

    private final Boolean zzb(zzf zzfVar) {
        try {
            if (zzfVar.zzm() != -2147483648L) {
                if (zzfVar.zzm() == Wrappers.packageManager(this.zzk.zzm()).getPackageInfo(zzfVar.zzc(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = Wrappers.packageManager(this.zzk.zzm()).getPackageInfo(zzfVar.zzc(), 0).versionName;
                if (zzfVar.zzl() != null && zzfVar.zzl().equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    final void zzr() {
        zzx();
        zzn();
        if (this.zzm) {
            return;
        }
        this.zzm = true;
        if (zzad()) {
            int iZza = zza(this.zzv);
            int iZzae = this.zzk.zzx().zzae();
            zzx();
            if (iZza > iZzae) {
                this.zzk.zzq().zze().zza("Panic: can't downgrade version. Previous, current version", Integer.valueOf(iZza), Integer.valueOf(iZzae));
            } else if (iZza < iZzae) {
                if (zza(iZzae, this.zzv)) {
                    this.zzk.zzq().zzw().zza("Storage version upgraded. Previous, current version", Integer.valueOf(iZza), Integer.valueOf(iZzae));
                } else {
                    this.zzk.zzq().zze().zza("Storage version upgrade failed. Previous, current version", Integer.valueOf(iZza), Integer.valueOf(iZzae));
                }
            }
        }
    }

    private final boolean zzad() throws IllegalStateException {
        FileLock fileLock;
        zzx();
        if (this.zzk.zza().zza(zzat.zzbi) && (fileLock = this.zzu) != null && fileLock.isValid()) {
            this.zzk.zzq().zzw().zza("Storage concurrent access okay");
            return true;
        }
        try {
            this.zzv = new RandomAccessFile(new File(this.zzk.zzm().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.zzu = this.zzv.tryLock();
            if (this.zzu != null) {
                this.zzk.zzq().zzw().zza("Storage concurrent access okay");
                return true;
            }
            this.zzk.zzq().zze().zza("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            this.zzk.zzq().zze().zza("Failed to acquire storage lock", e);
            return false;
        } catch (IOException e2) {
            this.zzk.zzq().zze().zza("Failed to access storage lock file", e2);
            return false;
        } catch (OverlappingFileLockException e3) {
            this.zzk.zzq().zzh().zza("Storage lock already acquired", e3);
            return false;
        }
    }

    private final int zza(FileChannel fileChannel) throws IllegalStateException, IOException {
        zzx();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.zzk.zzq().zze().zza("Bad channel to read from");
            return 0;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        try {
            fileChannel.position(0L);
            int i = fileChannel.read(byteBufferAllocate);
            if (i == 4) {
                byteBufferAllocate.flip();
                return byteBufferAllocate.getInt();
            }
            if (i != -1) {
                this.zzk.zzq().zzh().zza("Unexpected data length. Bytes read", Integer.valueOf(i));
            }
            return 0;
        } catch (IOException e) {
            this.zzk.zzq().zze().zza("Failed to read from channel", e);
            return 0;
        }
    }

    private final boolean zza(int i, FileChannel fileChannel) throws IllegalStateException, IOException {
        zzx();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.zzk.zzq().zze().zza("Bad channel to read from");
            return false;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.flip();
        try {
            fileChannel.truncate(0L);
            if (this.zzk.zza().zza(zzat.zzbt) && Build.VERSION.SDK_INT <= 19) {
                fileChannel.position(0L);
            }
            fileChannel.write(byteBufferAllocate);
            fileChannel.force(true);
            if (fileChannel.size() != 4) {
                this.zzk.zzq().zze().zza("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
            }
            return true;
        } catch (IOException e) {
            this.zzk.zzq().zze().zza("Failed to write to channel", e);
            return false;
        }
    }

    final void zza(zzn zznVar) throws IllegalStateException {
        if (this.zzw != null) {
            this.zzx = new ArrayList();
            this.zzx.addAll(this.zzw);
        }
        zzac zzacVarZze = zze();
        String str = zznVar.zza;
        Preconditions.checkNotEmpty(str);
        zzacVarZze.zzc();
        zzacVarZze.zzaj();
        try {
            SQLiteDatabase sQLiteDatabaseC_ = zzacVarZze.c_();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseC_.delete("apps", "app_id=?", strArr) + 0 + sQLiteDatabaseC_.delete("events", "app_id=?", strArr) + sQLiteDatabaseC_.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseC_.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseC_.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseC_.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseC_.delete("queue", "app_id=?", strArr) + sQLiteDatabaseC_.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseC_.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseC_.delete("default_event_params", "app_id=?", strArr);
            if (iDelete > 0) {
                zzacVarZze.zzq().zzw().zza("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e) {
            zzacVarZze.zzq().zze().zza("Error resetting analytics data. appId, error", zzex.zza(str), e);
        }
        if (zznVar.zzh) {
            zzb(zznVar);
        }
    }

    final void zza(zzkw zzkwVar, zzn zznVar) throws IllegalStateException {
        zzx();
        zzn();
        if (zze(zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            int iZzb = this.zzk.zzh().zzb(zzkwVar.zza);
            if (iZzb != 0) {
                this.zzk.zzh();
                this.zzk.zzh().zza(zznVar.zza, iZzb, "_ev", zzkx.zza(zzkwVar.zza, 24, true), zzkwVar.zza != null ? zzkwVar.zza.length() : 0);
                return;
            }
            int iZzb2 = this.zzk.zzh().zzb(zzkwVar.zza, zzkwVar.zza());
            if (iZzb2 != 0) {
                this.zzk.zzh();
                String strZza = zzkx.zza(zzkwVar.zza, 24, true);
                Object objZza = zzkwVar.zza();
                this.zzk.zzh().zza(zznVar.zza, iZzb2, "_ev", strZza, (objZza == null || !((objZza instanceof String) || (objZza instanceof CharSequence))) ? 0 : String.valueOf(objZza).length());
                return;
            }
            Object objZzc = this.zzk.zzh().zzc(zzkwVar.zza, zzkwVar.zza());
            if (objZzc == null) {
                return;
            }
            if ("_sid".equals(zzkwVar.zza)) {
                long j = zzkwVar.zzb;
                String str = zzkwVar.zze;
                long jLongValue = 0;
                zzky zzkyVarZzc = zze().zzc(zznVar.zza, "_sno");
                if (zzkyVarZzc != null && (zzkyVarZzc.zze instanceof Long)) {
                    jLongValue = ((Long) zzkyVarZzc.zze).longValue();
                } else {
                    if (zzkyVarZzc != null) {
                        this.zzk.zzq().zzh().zza("Retrieved last session number from database does not contain a valid (long) value", zzkyVarZzc.zze);
                    }
                    zzan zzanVarZza = zze().zza(zznVar.zza, "_s");
                    if (zzanVarZza != null) {
                        jLongValue = zzanVarZza.zzc;
                        this.zzk.zzq().zzw().zza("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                    }
                }
                zza(new zzkw("_sno", j, Long.valueOf(jLongValue + 1), str), zznVar);
            }
            zzky zzkyVar = new zzky(zznVar.zza, zzkwVar.zze, zzkwVar.zza, zzkwVar.zzb, objZzc);
            this.zzk.zzq().zzw().zza("Setting user property", this.zzk.zzi().zzc(zzkyVar.zzc), objZzc);
            zze().zze();
            try {
                zzc(zznVar);
                boolean zZza = zze().zza(zzkyVar);
                zze().b_();
                if (!zZza) {
                    this.zzk.zzq().zze().zza("Too many unique user properties are set. Ignoring user property", this.zzk.zzi().zzc(zzkyVar.zzc), zzkyVar.zze);
                    this.zzk.zzh().zza(zznVar.zza, 9, (String) null, (String) null, 0);
                }
            } finally {
                zze().zzg();
            }
        }
    }

    final void zzb(zzkw zzkwVar, zzn zznVar) throws IllegalStateException {
        zzx();
        zzn();
        if (zze(zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            if ("_npa".equals(zzkwVar.zza) && zznVar.zzs != null) {
                this.zzk.zzq().zzv().zza("Falling back to manifest metadata value for ad personalization");
                zza(new zzkw("_npa", this.zzk.zzl().currentTimeMillis(), Long.valueOf(zznVar.zzs.booleanValue() ? 1L : 0L), "auto"), zznVar);
                return;
            }
            this.zzk.zzq().zzv().zza("Removing user property", this.zzk.zzi().zzc(zzkwVar.zza));
            zze().zze();
            try {
                zzc(zznVar);
                zze().zzb(zznVar.zza, zzkwVar.zza);
                zze().b_();
                this.zzk.zzq().zzv().zza("User property removed", this.zzk.zzi().zzc(zzkwVar.zza));
            } finally {
                zze().zzg();
            }
        }
    }

    final void zza(zzkm zzkmVar) {
        this.zzp++;
    }

    final void zzs() {
        this.zzq++;
    }

    final zzgb zzu() {
        return this.zzk;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x049c A[Catch: all -> 0x04c7, TryCatch #0 {all -> 0x04c7, blocks: (B:24:0x009e, B:26:0x00ac, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:63:0x01d5, B:65:0x01e0, B:70:0x01ef, B:72:0x01f7, B:74:0x01fd, B:78:0x020c, B:80:0x020f, B:83:0x0234, B:85:0x0239, B:91:0x0259, B:94:0x026d, B:96:0x0294, B:97:0x02a2, B:99:0x02d9, B:100:0x02dc, B:102:0x02e0, B:103:0x02e3, B:105:0x0304, B:145:0x03e6, B:146:0x03eb, B:156:0x0457, B:158:0x0467, B:160:0x0481, B:161:0x0488, B:165:0x04b8, B:108:0x0320, B:113:0x034b, B:115:0x0353, B:117:0x035d, B:121:0x0371, B:125:0x037f, B:129:0x038a, B:132:0x039d, B:137:0x03c8, B:139:0x03ce, B:140:0x03d3, B:142:0x03d9, B:135:0x03b0, B:122:0x0377, B:111:0x0333, B:149:0x0403, B:151:0x043a, B:152:0x043d, B:154:0x0441, B:155:0x0444, B:162:0x049c, B:164:0x04a0, B:88:0x0249, B:59:0x01bf, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe), top: B:172:0x009e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d5 A[Catch: all -> 0x04c7, TryCatch #0 {all -> 0x04c7, blocks: (B:24:0x009e, B:26:0x00ac, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:63:0x01d5, B:65:0x01e0, B:70:0x01ef, B:72:0x01f7, B:74:0x01fd, B:78:0x020c, B:80:0x020f, B:83:0x0234, B:85:0x0239, B:91:0x0259, B:94:0x026d, B:96:0x0294, B:97:0x02a2, B:99:0x02d9, B:100:0x02dc, B:102:0x02e0, B:103:0x02e3, B:105:0x0304, B:145:0x03e6, B:146:0x03eb, B:156:0x0457, B:158:0x0467, B:160:0x0481, B:161:0x0488, B:165:0x04b8, B:108:0x0320, B:113:0x034b, B:115:0x0353, B:117:0x035d, B:121:0x0371, B:125:0x037f, B:129:0x038a, B:132:0x039d, B:137:0x03c8, B:139:0x03ce, B:140:0x03d3, B:142:0x03d9, B:135:0x03b0, B:122:0x0377, B:111:0x0333, B:149:0x0403, B:151:0x043a, B:152:0x043d, B:154:0x0441, B:155:0x0444, B:162:0x049c, B:164:0x04a0, B:88:0x0249, B:59:0x01bf, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe), top: B:172:0x009e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020f A[Catch: all -> 0x04c7, TryCatch #0 {all -> 0x04c7, blocks: (B:24:0x009e, B:26:0x00ac, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:63:0x01d5, B:65:0x01e0, B:70:0x01ef, B:72:0x01f7, B:74:0x01fd, B:78:0x020c, B:80:0x020f, B:83:0x0234, B:85:0x0239, B:91:0x0259, B:94:0x026d, B:96:0x0294, B:97:0x02a2, B:99:0x02d9, B:100:0x02dc, B:102:0x02e0, B:103:0x02e3, B:105:0x0304, B:145:0x03e6, B:146:0x03eb, B:156:0x0457, B:158:0x0467, B:160:0x0481, B:161:0x0488, B:165:0x04b8, B:108:0x0320, B:113:0x034b, B:115:0x0353, B:117:0x035d, B:121:0x0371, B:125:0x037f, B:129:0x038a, B:132:0x039d, B:137:0x03c8, B:139:0x03ce, B:140:0x03d3, B:142:0x03d9, B:135:0x03b0, B:122:0x0377, B:111:0x0333, B:149:0x0403, B:151:0x043a, B:152:0x043d, B:154:0x0441, B:155:0x0444, B:162:0x049c, B:164:0x04a0, B:88:0x0249, B:59:0x01bf, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe), top: B:172:0x009e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0239 A[Catch: all -> 0x04c7, TryCatch #0 {all -> 0x04c7, blocks: (B:24:0x009e, B:26:0x00ac, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:63:0x01d5, B:65:0x01e0, B:70:0x01ef, B:72:0x01f7, B:74:0x01fd, B:78:0x020c, B:80:0x020f, B:83:0x0234, B:85:0x0239, B:91:0x0259, B:94:0x026d, B:96:0x0294, B:97:0x02a2, B:99:0x02d9, B:100:0x02dc, B:102:0x02e0, B:103:0x02e3, B:105:0x0304, B:145:0x03e6, B:146:0x03eb, B:156:0x0457, B:158:0x0467, B:160:0x0481, B:161:0x0488, B:165:0x04b8, B:108:0x0320, B:113:0x034b, B:115:0x0353, B:117:0x035d, B:121:0x0371, B:125:0x037f, B:129:0x038a, B:132:0x039d, B:137:0x03c8, B:139:0x03ce, B:140:0x03d3, B:142:0x03d9, B:135:0x03b0, B:122:0x0377, B:111:0x0333, B:149:0x0403, B:151:0x043a, B:152:0x043d, B:154:0x0441, B:155:0x0444, B:162:0x049c, B:164:0x04a0, B:88:0x0249, B:59:0x01bf, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe), top: B:172:0x009e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0259 A[Catch: all -> 0x04c7, TRY_LEAVE, TryCatch #0 {all -> 0x04c7, blocks: (B:24:0x009e, B:26:0x00ac, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:63:0x01d5, B:65:0x01e0, B:70:0x01ef, B:72:0x01f7, B:74:0x01fd, B:78:0x020c, B:80:0x020f, B:83:0x0234, B:85:0x0239, B:91:0x0259, B:94:0x026d, B:96:0x0294, B:97:0x02a2, B:99:0x02d9, B:100:0x02dc, B:102:0x02e0, B:103:0x02e3, B:105:0x0304, B:145:0x03e6, B:146:0x03eb, B:156:0x0457, B:158:0x0467, B:160:0x0481, B:161:0x0488, B:165:0x04b8, B:108:0x0320, B:113:0x034b, B:115:0x0353, B:117:0x035d, B:121:0x0371, B:125:0x037f, B:129:0x038a, B:132:0x039d, B:137:0x03c8, B:139:0x03ce, B:140:0x03d3, B:142:0x03d9, B:135:0x03b0, B:122:0x0377, B:111:0x0333, B:149:0x0403, B:151:0x043a, B:152:0x043d, B:154:0x0441, B:155:0x0444, B:162:0x049c, B:164:0x04a0, B:88:0x0249, B:59:0x01bf, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe), top: B:172:0x009e, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void zzb(com.google.android.gms.measurement.internal.zzn r22) throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.zzb(com.google.android.gms.measurement.internal.zzn):void");
    }

    private final zzn zzb(String str) throws IllegalStateException {
        zzf zzfVarZzb = zze().zzb(str);
        if (zzfVarZzb == null || TextUtils.isEmpty(zzfVarZzb.zzl())) {
            this.zzk.zzq().zzv().zza("No app data available; dropping", str);
            return null;
        }
        Boolean boolZzb = zzb(zzfVarZzb);
        if (boolZzb != null && !boolZzb.booleanValue()) {
            this.zzk.zzq().zze().zza("App version does not match; dropping. appId", zzex.zza(str));
            return null;
        }
        return new zzn(str, zzfVarZzb.zze(), zzfVarZzb.zzl(), zzfVarZzb.zzm(), zzfVarZzb.zzn(), zzfVarZzb.zzo(), zzfVarZzb.zzp(), (String) null, zzfVarZzb.zzr(), false, zzfVarZzb.zzi(), zzfVarZzb.zzae(), 0L, 0, zzfVarZzb.zzaf(), zzfVarZzb.zzag(), false, zzfVarZzb.zzf(), zzfVarZzb.zzah(), zzfVarZzb.zzq(), zzfVarZzb.zzai(), (zznq.zzb() && this.zzk.zza().zze(str, zzat.zzbj)) ? zzfVarZzb.zzg() : null, (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp)) ? zza(str).zza() : "");
    }

    final void zza(zzw zzwVar) throws IllegalStateException {
        zzn zznVarZzb = zzb(zzwVar.zza);
        if (zznVarZzb != null) {
            zza(zzwVar, zznVarZzb);
        }
    }

    final void zza(zzw zzwVar, zzn zznVar) {
        Preconditions.checkNotNull(zzwVar);
        Preconditions.checkNotEmpty(zzwVar.zza);
        Preconditions.checkNotNull(zzwVar.zzb);
        Preconditions.checkNotNull(zzwVar.zzc);
        Preconditions.checkNotEmpty(zzwVar.zzc.zza);
        zzx();
        zzn();
        if (zze(zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            zzw zzwVar2 = new zzw(zzwVar);
            boolean z = false;
            zzwVar2.zze = false;
            zze().zze();
            try {
                zzw zzwVarZzd = zze().zzd(zzwVar2.zza, zzwVar2.zzc.zza);
                if (zzwVarZzd != null && !zzwVarZzd.zzb.equals(zzwVar2.zzb)) {
                    this.zzk.zzq().zzh().zza("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzk.zzi().zzc(zzwVar2.zzc.zza), zzwVar2.zzb, zzwVarZzd.zzb);
                }
                if (zzwVarZzd != null && zzwVarZzd.zze) {
                    zzwVar2.zzb = zzwVarZzd.zzb;
                    zzwVar2.zzd = zzwVarZzd.zzd;
                    zzwVar2.zzh = zzwVarZzd.zzh;
                    zzwVar2.zzf = zzwVarZzd.zzf;
                    zzwVar2.zzi = zzwVarZzd.zzi;
                    zzwVar2.zze = zzwVarZzd.zze;
                    zzwVar2.zzc = new zzkw(zzwVar2.zzc.zza, zzwVarZzd.zzc.zzb, zzwVar2.zzc.zza(), zzwVarZzd.zzc.zze);
                } else if (TextUtils.isEmpty(zzwVar2.zzf)) {
                    zzwVar2.zzc = new zzkw(zzwVar2.zzc.zza, zzwVar2.zzd, zzwVar2.zzc.zza(), zzwVar2.zzc.zze);
                    zzwVar2.zze = true;
                    z = true;
                }
                if (zzwVar2.zze) {
                    zzkw zzkwVar = zzwVar2.zzc;
                    zzky zzkyVar = new zzky(zzwVar2.zza, zzwVar2.zzb, zzkwVar.zza, zzkwVar.zzb, zzkwVar.zza());
                    if (zze().zza(zzkyVar)) {
                        this.zzk.zzq().zzv().zza("User property updated immediately", zzwVar2.zza, this.zzk.zzi().zzc(zzkyVar.zzc), zzkyVar.zze);
                    } else {
                        this.zzk.zzq().zze().zza("(2)Too many active user properties, ignoring", zzex.zza(zzwVar2.zza), this.zzk.zzi().zzc(zzkyVar.zzc), zzkyVar.zze);
                    }
                    if (z && zzwVar2.zzi != null) {
                        zzc(new zzar(zzwVar2.zzi, zzwVar2.zzd), zznVar);
                    }
                }
                if (zze().zza(zzwVar2)) {
                    this.zzk.zzq().zzv().zza("Conditional property added", zzwVar2.zza, this.zzk.zzi().zzc(zzwVar2.zzc.zza), zzwVar2.zzc.zza());
                } else {
                    this.zzk.zzq().zze().zza("Too many conditional properties, ignoring", zzex.zza(zzwVar2.zza), this.zzk.zzi().zzc(zzwVar2.zzc.zza), zzwVar2.zzc.zza());
                }
                zze().b_();
            } finally {
                zze().zzg();
            }
        }
    }

    final void zzb(zzw zzwVar) throws IllegalStateException {
        zzn zznVarZzb = zzb(zzwVar.zza);
        if (zznVarZzb != null) {
            zzb(zzwVar, zznVarZzb);
        }
    }

    final void zzb(zzw zzwVar, zzn zznVar) {
        Preconditions.checkNotNull(zzwVar);
        Preconditions.checkNotEmpty(zzwVar.zza);
        Preconditions.checkNotNull(zzwVar.zzc);
        Preconditions.checkNotEmpty(zzwVar.zzc.zza);
        zzx();
        zzn();
        if (zze(zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            zze().zze();
            try {
                zzc(zznVar);
                zzw zzwVarZzd = zze().zzd(zzwVar.zza, zzwVar.zzc.zza);
                if (zzwVarZzd != null) {
                    this.zzk.zzq().zzv().zza("Removing conditional user property", zzwVar.zza, this.zzk.zzi().zzc(zzwVar.zzc.zza));
                    zze().zze(zzwVar.zza, zzwVar.zzc.zza);
                    if (zzwVarZzd.zze) {
                        zze().zzb(zzwVar.zza, zzwVar.zzc.zza);
                    }
                    if (zzwVar.zzk != null) {
                        zzc(this.zzk.zzh().zza(zzwVar.zza, zzwVar.zzk.zza, zzwVar.zzk.zzb != null ? zzwVar.zzk.zzb.zzb() : null, zzwVarZzd.zzb, zzwVar.zzk.zzd, true, false, zzlj.zzb() && this.zzk.zza().zza(zzat.zzcs)), zznVar);
                    }
                } else {
                    this.zzk.zzq().zzh().zza("Conditional user property doesn't exist", zzex.zza(zzwVar.zza), this.zzk.zzi().zzc(zzwVar.zzc.zza));
                }
                zze().b_();
            } finally {
                zze().zzg();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.gms.measurement.internal.zzf zza(com.google.android.gms.measurement.internal.zzn r9, com.google.android.gms.measurement.internal.zzf r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.zza(com.google.android.gms.measurement.internal.zzn, com.google.android.gms.measurement.internal.zzf, java.lang.String):com.google.android.gms.measurement.internal.zzf");
    }

    final zzf zzc(zzn zznVar) {
        zzx();
        zzn();
        Preconditions.checkNotNull(zznVar);
        Preconditions.checkNotEmpty(zznVar.zza);
        zzf zzfVarZzb = zze().zzb(zznVar.zza);
        zzad zzadVarZzb = zzad.zza;
        if (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp)) {
            zzadVarZzb = zza(zznVar.zza).zzb(zzad.zza(zznVar.zzw));
        }
        String strZza = (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp) && !zzadVarZzb.zzc()) ? "" : this.zzj.zza(zznVar.zza);
        if (zzmz.zzb() && this.zzk.zza().zza(zzat.zzbp)) {
            if (zzfVarZzb == null) {
                zzfVarZzb = new zzf(this.zzk, zznVar.zza);
                if (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp)) {
                    if (zzadVarZzb.zze()) {
                        zzfVarZzb.zza(zza(zzadVarZzb));
                    }
                    if (zzadVarZzb.zzc()) {
                        zzfVarZzb.zze(strZza);
                    }
                } else {
                    zzfVarZzb.zza(zzz());
                    zzfVarZzb.zze(strZza);
                }
            } else if ((!zzmb.zzb() || !this.zzk.zza().zza(zzat.zzcp) || zzadVarZzb.zzc()) && !strZza.equals(zzfVarZzb.zzh())) {
                zzfVarZzb.zze(strZza);
                if (zzmb.zzb() && this.zzk.zza().zza(zzat.zzcp)) {
                    zzfVarZzb.zza(zza(zzadVarZzb));
                } else {
                    zzfVarZzb.zza(zzz());
                }
            }
            zzfVarZzb.zzb(zznVar.zzb);
            zzfVarZzb.zzc(zznVar.zzr);
            if (zznq.zzb() && this.zzk.zza().zze(zzfVarZzb.zzc(), zzat.zzbj)) {
                zzfVarZzb.zzd(zznVar.zzv);
            }
            if (!TextUtils.isEmpty(zznVar.zzk)) {
                zzfVarZzb.zzf(zznVar.zzk);
            }
            if (zznVar.zze != 0) {
                zzfVarZzb.zzd(zznVar.zze);
            }
            if (!TextUtils.isEmpty(zznVar.zzc)) {
                zzfVarZzb.zzg(zznVar.zzc);
            }
            zzfVarZzb.zzc(zznVar.zzj);
            if (zznVar.zzd != null) {
                zzfVarZzb.zzh(zznVar.zzd);
            }
            zzfVarZzb.zze(zznVar.zzf);
            zzfVarZzb.zza(zznVar.zzh);
            if (!TextUtils.isEmpty(zznVar.zzg)) {
                zzfVarZzb.zzi(zznVar.zzg);
            }
            if (!this.zzk.zza().zza(zzat.zzcf)) {
                zzfVarZzb.zzp(zznVar.zzl);
            }
            zzfVarZzb.zzb(zznVar.zzo);
            zzfVarZzb.zzc(zznVar.zzp);
            zzfVarZzb.zza(zznVar.zzs);
            zzfVarZzb.zzf(zznVar.zzt);
            if (zzfVarZzb.zza()) {
                zze().zza(zzfVarZzb);
            }
            return zzfVarZzb;
        }
        return zza(zznVar, zzfVarZzb, strZza);
    }

    final String zzd(zzn zznVar) throws IllegalStateException {
        try {
            return (String) this.zzk.zzp().zza(new zzks(this, zznVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            this.zzk.zzq().zze().zza("Failed to get app instance id. appId", zzex.zza(zznVar.zza), e);
            return null;
        }
    }

    final void zza(boolean z) throws IllegalStateException {
        zzab();
    }

    private final boolean zze(zzn zznVar) {
        return (zznq.zzb() && this.zzk.zza().zze(zznVar.zza, zzat.zzbj)) ? (TextUtils.isEmpty(zznVar.zzb) && TextUtils.isEmpty(zznVar.zzv) && TextUtils.isEmpty(zznVar.zzr)) ? false : true : (TextUtils.isEmpty(zznVar.zzb) && TextUtils.isEmpty(zznVar.zzr)) ? false : true;
    }
}
