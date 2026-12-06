package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xb8 extends pe8 {
    private static final xb8 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;

    static {
        xb8 xb8Var = new xb8();
        zzk = xb8Var;
        pe8.g(xb8.class, xb8Var);
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            yr1 yr1Var = yr1.R;
            return new if8(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", yr1Var, "zzi", yr1Var, "zzj"});
        }
        if (i2 == 3) {
            return new xb8();
        }
        if (i2 == 4) {
            return new jb8(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        throw null;
    }
}
