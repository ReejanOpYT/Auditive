package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ya8 extends pe8 {
    private static final ya8 zzf;
    private int zzb;
    private String zzd = VideoStream.RESOLUTION_UNKNOWN;
    private String zze = VideoStream.RESOLUTION_UNKNOWN;

    static {
        ya8 ya8Var = new ya8();
        zzf = ya8Var;
        pe8.g(ya8.class, ya8Var);
    }

    public static xa8 l() {
        return (xa8) zzf.d();
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new ya8();
        }
        if (i2 == 4) {
            return new xa8(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }

    public final /* synthetic */ void m(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }
}
