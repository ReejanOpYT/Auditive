package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yb8 extends pe8 {
    private static final yb8 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        yb8 yb8Var = new yb8();
        zzg = yb8Var;
        pe8.g(yb8.class, yb8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new yb8();
        }
        if (i2 == 4) {
            return new jb8(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        throw null;
    }
}
