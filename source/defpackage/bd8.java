package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bd8 extends pe8 {
    private static final bd8 zzf;
    private int zzb;
    private long zzd;
    private boolean zze;

    static {
        bd8 bd8Var = new bd8();
        zzf = bd8Var;
        pe8.g(bd8.class, bd8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new bd8();
        }
        if (i2 == 4) {
            return new uc8(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }
}
