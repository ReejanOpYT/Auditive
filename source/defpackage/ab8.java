package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ab8 extends pe8 {
    private static final ab8 zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private ue8 zzg = hf8.p;

    static {
        ab8 ab8Var = new ab8();
        zzh = ab8Var;
        pe8.g(ab8.class, ab8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", za8.class});
        }
        if (i2 == 3) {
            return new ab8();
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
