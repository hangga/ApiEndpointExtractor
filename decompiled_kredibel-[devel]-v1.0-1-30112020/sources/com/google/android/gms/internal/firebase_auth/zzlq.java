package com.google.android.gms.internal.firebase_auth;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzi' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: com.google.firebase:firebase-auth@@19.4.0 */
/* loaded from: classes.dex */
public class zzlq {
    public static final zzlq zza = new zzlq("DOUBLE", 0, zzlt.DOUBLE, 1);
    public static final zzlq zzb = new zzlq("FLOAT", 1, zzlt.FLOAT, 5);
    public static final zzlq zzc = new zzlq("INT64", 2, zzlt.LONG, 0);
    public static final zzlq zzd = new zzlq("UINT64", 3, zzlt.LONG, 0);
    public static final zzlq zze = new zzlq("INT32", 4, zzlt.INT, 0);
    public static final zzlq zzf = new zzlq("FIXED64", 5, zzlt.LONG, 1);
    public static final zzlq zzg = new zzlq("FIXED32", 6, zzlt.INT, 5);
    public static final zzlq zzh = new zzlq("BOOL", 7, zzlt.BOOLEAN, 0);
    public static final zzlq zzi;
    public static final zzlq zzj;
    public static final zzlq zzk;
    public static final zzlq zzl;
    public static final zzlq zzm;
    public static final zzlq zzn;
    public static final zzlq zzo;
    public static final zzlq zzp;
    public static final zzlq zzq;
    public static final zzlq zzr;
    private static final /* synthetic */ zzlq[] zzu;
    private final zzlt zzs;
    private final int zzt;

    public static zzlq[] values() {
        return (zzlq[]) zzu.clone();
    }

    private zzlq(String str, int i, zzlt zzltVar, int i2) {
        this.zzs = zzltVar;
        this.zzt = i2;
    }

    public final zzlt zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }

    /* synthetic */ zzlq(String str, int i, zzlt zzltVar, int i2, zzln zzlnVar) {
        this(str, i, zzltVar, i2);
    }

    static {
        final int i = 2;
        final int i2 = 3;
        final zzlt zzltVar = zzlt.STRING;
        final int i3 = 8;
        final String str = "STRING";
        zzi = new zzlq(str, i3, zzltVar, i) { // from class: com.google.android.gms.internal.firebase_auth.zzlp
            {
                int i4 = 8;
                int i5 = 2;
                zzln zzlnVar = null;
            }
        };
        final zzlt zzltVar2 = zzlt.MESSAGE;
        final int i4 = 9;
        final String str2 = "GROUP";
        zzj = new zzlq(str2, i4, zzltVar2, i2) { // from class: com.google.android.gms.internal.firebase_auth.zzls
            {
                int i5 = 9;
                int i6 = 3;
                zzln zzlnVar = null;
            }
        };
        final zzlt zzltVar3 = zzlt.MESSAGE;
        final int i5 = 10;
        final String str3 = "MESSAGE";
        zzk = new zzlq(str3, i5, zzltVar3, i) { // from class: com.google.android.gms.internal.firebase_auth.zzlr
            {
                int i6 = 10;
                int i7 = 2;
                zzln zzlnVar = null;
            }
        };
        final zzlt zzltVar4 = zzlt.BYTE_STRING;
        final int i6 = 11;
        final String str4 = "BYTES";
        zzl = new zzlq(str4, i6, zzltVar4, i) { // from class: com.google.android.gms.internal.firebase_auth.zzlu
            {
                int i7 = 11;
                int i8 = 2;
                zzln zzlnVar = null;
            }
        };
        zzm = new zzlq("UINT32", 12, zzlt.INT, 0);
        zzn = new zzlq("ENUM", 13, zzlt.ENUM, 0);
        zzo = new zzlq("SFIXED32", 14, zzlt.INT, 5);
        zzp = new zzlq("SFIXED64", 15, zzlt.LONG, 1);
        zzq = new zzlq("SINT32", 16, zzlt.INT, 0);
        zzr = new zzlq("SINT64", 17, zzlt.LONG, 0);
        zzu = new zzlq[]{zza, zzb, zzc, zzd, zze, zzf, zzg, zzh, zzi, zzj, zzk, zzl, zzm, zzn, zzo, zzp, zzq, zzr};
    }
}
