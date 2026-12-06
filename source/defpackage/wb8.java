package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wb8 extends pe8 {
    private static final wb8 zzg;
    private int zzb;
    private long zzd;
    private te8 zze;
    private te8 zzf;

    static {
        wb8 wb8Var = new wb8();
        zzg = wb8Var;
        pe8.g(wb8.class, wb8Var);
    }

    public wb8() {
        ye8 ye8Var = ye8.p;
        this.zze = ye8Var;
        this.zzf = ye8Var;
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new wb8();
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
