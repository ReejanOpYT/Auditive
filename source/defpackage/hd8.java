package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hd8 extends pe8 {
    private static final hd8 zzh;
    private int zzb;
    private String zzd = VideoStream.RESOLUTION_UNKNOWN;
    private long zze;
    private long zzf;
    private id8 zzg;

    static {
        hd8 hd8Var = new hd8();
        zzh = hd8Var;
        pe8.g(hd8.class, hd8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new hd8();
        }
        if (i2 == 4) {
            return new uc8(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        throw null;
    }
}
