package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h38 extends pe8 {
    private static final h38 zzg;
    private int zzb;
    private long zzd;
    private long zze;
    private int zzf;

    static {
        h38 h38Var = new h38();
        zzg = h38Var;
        pe8.g(h38.class, h38Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new h38();
        }
        if (i2 == 4) {
            return new b38(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        throw null;
    }
}
