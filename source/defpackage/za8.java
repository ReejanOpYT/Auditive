package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class za8 extends pe8 {
    private static final za8 zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        za8 za8Var = new za8();
        zzh = za8Var;
        pe8.g(za8.class, za8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new za8();
        }
        if (i2 == 4) {
            return new b38(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        throw null;
    }
}
