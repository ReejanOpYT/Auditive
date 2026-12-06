package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ta8 extends pe8 {
    private static final ta8 zzm;
    private int zzb;
    private long zze;
    private long zzf;
    private int zzh;
    private boolean zzi;
    private long zzk;
    private long zzl;
    private String zzd = VideoStream.RESOLUTION_UNKNOWN;
    private ue8 zzg = hf8.p;
    private String zzj = VideoStream.RESOLUTION_UNKNOWN;

    static {
        ta8 ta8Var = new ta8();
        zzm = ta8Var;
        pe8.g(ta8.class, ta8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004\u001b\u0005င\u0003\u0006ဇ\u0004\u0007ဈ\u0005\bဂ\u0006\tဂ\u0007", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", sa8.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new ta8();
        }
        if (i2 == 4) {
            return new b38(zzm);
        }
        if (i2 == 5) {
            return zzm;
        }
        throw null;
    }
}
