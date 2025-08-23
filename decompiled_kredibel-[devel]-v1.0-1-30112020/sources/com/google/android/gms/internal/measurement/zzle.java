package com.google.android.gms.internal.measurement;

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
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public class zzle {
    public static final zzle zza = new zzle("DOUBLE", 0, zzlh.DOUBLE, 1);
    public static final zzle zzb = new zzle("FLOAT", 1, zzlh.FLOAT, 5);
    public static final zzle zzc = new zzle("INT64", 2, zzlh.LONG, 0);
    public static final zzle zzd = new zzle("UINT64", 3, zzlh.LONG, 0);
    public static final zzle zze = new zzle("INT32", 4, zzlh.INT, 0);
    public static final zzle zzf = new zzle("FIXED64", 5, zzlh.LONG, 1);
    public static final zzle zzg = new zzle("FIXED32", 6, zzlh.INT, 5);
    public static final zzle zzh = new zzle("BOOL", 7, zzlh.BOOLEAN, 0);
    public static final zzle zzi;
    public static final zzle zzj;
    public static final zzle zzk;
    public static final zzle zzl;
    public static final zzle zzm;
    public static final zzle zzn;
    public static final zzle zzo;
    public static final zzle zzp;
    public static final zzle zzq;
    public static final zzle zzr;
    private static final /* synthetic */ zzle[] zzu;
    private final zzlh zzs;
    private final int zzt;

    public static zzle[] values() {
        return (zzle[]) zzu.clone();
    }

    private zzle(String str, int i, zzlh zzlhVar, int i2) {
        this.zzs = zzlhVar;
        this.zzt = i2;
    }

    public final zzlh zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }

    /* synthetic */ zzle(String str, int i, zzlh zzlhVar, int i2, zzlb zzlbVar) {
        this(str, i, zzlhVar, i2);
    }

    static {
        final int i = 2;
        final int i2 = 3;
        final zzlh zzlhVar = zzlh.STRING;
        final int i3 = 8;
        final String str = "STRING";
        zzi = new zzle(str, i3, zzlhVar, i) { // from class: com.google.android.gms.internal.measurement.zzld
            {
                int i4 = 8;
                int i5 = 2;
                zzlb zzlbVar = null;
            }
        };
        final zzlh zzlhVar2 = zzlh.MESSAGE;
        final int i4 = 9;
        final String str2 = "GROUP";
        zzj = new zzle(str2, i4, zzlhVar2, i2) { // from class: com.google.android.gms.internal.measurement.zzlg
            {
                int i5 = 9;
                int i6 = 3;
                zzlb zzlbVar = null;
            }
        };
        final zzlh zzlhVar3 = zzlh.MESSAGE;
        final int i5 = 10;
        final String str3 = "MESSAGE";
        zzk = new zzle(str3, i5, zzlhVar3, i) { // from class: com.google.android.gms.internal.measurement.zzlf
            {
                int i6 = 10;
                int i7 = 2;
                zzlb zzlbVar = null;
            }
        };
        final zzlh zzlhVar4 = zzlh.BYTE_STRING;
        final int i6 = 11;
        final String str4 = "BYTES";
        zzl = new zzle(str4, i6, zzlhVar4, i) { // from class: com.google.android.gms.internal.measurement.zzli
            {
                int i7 = 11;
                int i8 = 2;
                zzlb zzlbVar = null;
            }
        };
        zzm = new zzle("UINT32", 12, zzlh.INT, 0);
        zzn = new zzle("ENUM", 13, zzlh.ENUM, 0);
        zzo = new zzle("SFIXED32", 14, zzlh.INT, 5);
        zzp = new zzle("SFIXED64", 15, zzlh.LONG, 1);
        zzq = new zzle("SINT32", 16, zzlh.INT, 0);
        zzr = new zzle("SINT64", 17, zzlh.LONG, 0);
        zzu = new zzle[]{zza, zzb, zzc, zzd, zze, zzf, zzg, zzh, zzi, zzj, zzk, zzl, zzm, zzn, zzo, zzp, zzq, zzr};
    }
}
