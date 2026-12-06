package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g38 extends pe8 {
    private static final g38 zzd;
    private ue8 zzb = hf8.p;

    static {
        g38 g38Var = new g38();
        zzd = g38Var;
        pe8.g(g38.class, g38Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", h38.class});
        }
        if (i2 == 3) {
            return new g38();
        }
        if (i2 == 4) {
            return new b38(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        throw null;
    }
}
