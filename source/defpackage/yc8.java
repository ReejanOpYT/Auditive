package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yc8 extends pe8 {
    private static final yc8 zze;
    private int zzb;
    private String zzd = VideoStream.RESOLUTION_UNKNOWN;

    static {
        yc8 yc8Var = new yc8();
        zze = yc8Var;
        pe8.g(yc8.class, yc8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new yc8();
        }
        if (i2 == 4) {
            return new uc8(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        throw null;
    }
}
