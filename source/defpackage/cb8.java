package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cb8 extends pe8 {
    private static final cb8 zzl;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private gd8 zzg;
    private boolean zzh;
    private long zzj;
    private long zzk;
    private String zzd = VideoStream.RESOLUTION_UNKNOWN;
    private se8 zzi = qe8.p;

    static {
        cb8 cb8Var = new cb8();
        zzl = cb8Var;
        pe8.g(cb8.class, cb8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဉ\u0003\u0004ဇ\u0004\u0005ࠬ\u0006ဇ\u0002\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzb", "zzd", "zze", "zzg", "zzh", "zzi", j98.m, "zzf", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new cb8();
        }
        if (i2 == 4) {
            return new b38(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        throw null;
    }
}
