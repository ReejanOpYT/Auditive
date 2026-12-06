package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cc8 extends pe8 {
    private static final cc8 zzg;
    private int zzb;
    private ue8 zzd;
    private ue8 zze;
    private oc8 zzf;

    static {
        cc8 cc8Var = new cc8();
        zzg = cc8Var;
        pe8.g(cc8.class, cc8Var);
    }

    public cc8() {
        hf8 hf8Var = hf8.p;
        this.zzd = hf8Var;
        this.zze = hf8Var;
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzb", "zzd", zc8.class, "zze", wa8.class, "zzf"});
        }
        if (i2 == 3) {
            return new cc8();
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
