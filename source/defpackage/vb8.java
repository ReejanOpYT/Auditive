package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vb8 extends pe8 {
    private static final vb8 zzh;
    private int zzb;
    private float zze;
    private int zzg;
    private String zzd = VideoStream.RESOLUTION_UNKNOWN;
    private re8 zzf = me8.p;

    static {
        vb8 vb8Var = new vb8();
        zzh = vb8Var;
        pe8.g(vb8.class, vb8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002ခ\u0001\u0003$\u0004င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new vb8();
        }
        if (i2 == 4) {
            return new jb8(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        throw null;
    }
}
