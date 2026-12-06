package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nc8 extends pe8 {
    private static final nc8 zzh;
    private int zzb;
    private String zzd = VideoStream.RESOLUTION_UNKNOWN;
    private ue8 zze;
    private ue8 zzf;
    private boolean zzg;

    static {
        nc8 nc8Var = new nc8();
        zzh = nc8Var;
        pe8.g(nc8.class, nc8Var);
    }

    public nc8() {
        hf8 hf8Var = hf8.p;
        this.zze = hf8Var;
        this.zzf = hf8Var;
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzb", "zzd", "zze", ib8.class, "zzf", ya8.class, "zzg"});
        }
        if (i2 == 3) {
            return new nc8();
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
