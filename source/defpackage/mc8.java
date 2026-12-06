package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mc8 extends pe8 {
    private static final mc8 zzg;
    private int zzb;
    private long zzd;
    private long zze;
    private ue8 zzf = hf8.p;

    static {
        mc8 mc8Var = new mc8();
        zzg = mc8Var;
        pe8.g(mc8.class, mc8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", nc8.class});
        }
        if (i2 == 3) {
            return new mc8();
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
