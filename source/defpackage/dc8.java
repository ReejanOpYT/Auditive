package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dc8 extends pe8 {
    private static final dc8 zze;
    private int zzb;
    private int zzd;

    static {
        dc8 dc8Var = new dc8();
        zze = dc8Var;
        pe8.g(dc8.class, dc8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzd", b98.p});
        }
        if (i2 == 3) {
            return new dc8();
        }
        if (i2 == 4) {
            return new jb8(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        throw null;
    }
}
