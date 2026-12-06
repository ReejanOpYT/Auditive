package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oc8 extends pe8 {
    private static final oc8 zze;
    private int zzb;
    private o98 zzd;

    static {
        oc8 oc8Var = new oc8();
        zze = oc8Var;
        pe8.g(oc8.class, oc8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new oc8();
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
