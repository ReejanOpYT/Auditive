package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sa8 extends pe8 {
    private static final sa8 zzf;
    private int zzb;
    private String zzd = VideoStream.RESOLUTION_UNKNOWN;
    private long zze;

    static {
        sa8 sa8Var = new sa8();
        zzf = sa8Var;
        pe8.g(sa8.class, sa8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new sa8();
        }
        if (i2 == 4) {
            return new b38(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }
}
