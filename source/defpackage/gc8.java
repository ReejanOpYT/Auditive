package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gc8 extends pe8 {
    private static final gc8 zze;
    private int zzb;
    private int zzd;

    static {
        gc8 gc8Var = new gc8();
        zze = gc8Var;
        pe8.g(gc8.class, gc8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzd", h98.p});
        }
        if (i2 == 3) {
            return new gc8();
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
