package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;

/* compiled from: com.google.android.gms:play-services-basement@@17.1.1 */
/* loaded from: classes.dex */
final class zze extends GmsClientSupervisor implements Handler.Callback {
    private final Handler mHandler;
    private final Context zzef;
    private final HashMap<GmsClientSupervisor.zza, zzg> zzee = new HashMap<>();
    private final ConnectionTracker zzeg = ConnectionTracker.getInstance();
    private final long zzeh = 5000;
    private final long zzei = 300000;

    zze(Context context) {
        this.zzef = context.getApplicationContext();
        this.mHandler = new com.google.android.gms.internal.common.zzi(context.getMainLooper(), this);
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final boolean zza(GmsClientSupervisor.zza zzaVar, ServiceConnection serviceConnection, String str) {
        boolean zIsBound;
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzee) {
            zzg zzgVar = this.zzee.get(zzaVar);
            if (zzgVar == null) {
                zzgVar = new zzg(this, zzaVar);
                zzgVar.zza(serviceConnection, serviceConnection, str);
                zzgVar.zzf(str);
                this.zzee.put(zzaVar, zzgVar);
            } else {
                this.mHandler.removeMessages(0, zzaVar);
                if (zzgVar.zza(serviceConnection)) {
                    String strValueOf = String.valueOf(zzaVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(strValueOf);
                    throw new IllegalStateException(sb.toString());
                }
                zzgVar.zza(serviceConnection, serviceConnection, str);
                int state = zzgVar.getState();
                if (state == 1) {
                    serviceConnection.onServiceConnected(zzgVar.getComponentName(), zzgVar.getBinder());
                } else if (state == 2) {
                    zzgVar.zzf(str);
                }
            }
            zIsBound = zzgVar.isBound();
        }
        return zIsBound;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final void zzb(GmsClientSupervisor.zza zzaVar, ServiceConnection serviceConnection, String str) {
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzee) {
            zzg zzgVar = this.zzee.get(zzaVar);
            if (zzgVar == null) {
                String strValueOf = String.valueOf(zzaVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(strValueOf);
                throw new IllegalStateException(sb.toString());
            }
            if (!zzgVar.zza(serviceConnection)) {
                String strValueOf2 = String.valueOf(zzaVar);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(strValueOf2);
                throw new IllegalStateException(sb2.toString());
            }
            zzgVar.zza(serviceConnection, str);
            if (zzgVar.zzs()) {
                this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(0, zzaVar), this.zzeh);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.zzee) {
                GmsClientSupervisor.zza zzaVar = (GmsClientSupervisor.zza) message.obj;
                zzg zzgVar = this.zzee.get(zzaVar);
                if (zzgVar != null && zzgVar.zzs()) {
                    if (zzgVar.isBound()) {
                        zzgVar.zzg("GmsClientSupervisor");
                    }
                    this.zzee.remove(zzaVar);
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.zzee) {
            GmsClientSupervisor.zza zzaVar2 = (GmsClientSupervisor.zza) message.obj;
            zzg zzgVar2 = this.zzee.get(zzaVar2);
            if (zzgVar2 != null && zzgVar2.getState() == 3) {
                String strValueOf = String.valueOf(zzaVar2);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 47);
                sb.append("Timeout waiting for ServiceConnection callback ");
                sb.append(strValueOf);
                Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                ComponentName componentName = zzgVar2.getComponentName();
                if (componentName == null) {
                    componentName = zzaVar2.getComponentName();
                }
                if (componentName == null) {
                    componentName = new ComponentName(zzaVar2.getPackage(), EnvironmentCompat.MEDIA_UNKNOWN);
                }
                zzgVar2.onServiceDisconnected(componentName);
            }
        }
        return true;
    }
}
