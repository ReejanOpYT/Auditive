package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ra8 extends pe8 {
    private static final ra8 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        ra8 ra8Var = new ra8();
        zzf = ra8Var;
        pe8.g(ra8.class, ra8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzb", "zzd", b98.m, "zze"});
        }
        if (i2 == 3) {
            return new ra8();
        }
        if (i2 == 4) {
            return new b38(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }
}
