package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f38 extends pe8 {
    private static final f38 zzg;
    private ue8 zzb;
    private ue8 zzd;
    private ue8 zze;
    private ue8 zzf;

    static {
        f38 f38Var = new f38();
        zzg = f38Var;
        pe8.g(f38.class, f38Var);
    }

    public f38() {
        hf8 hf8Var = hf8.p;
        this.zzb = hf8Var;
        this.zzd = hf8Var;
        this.zze = hf8Var;
        this.zzf = hf8Var;
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzg, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b", new Object[]{"zzb", d38.class, "zzd", c38.class, "zze", d38.class, "zzf", c38.class});
        }
        if (i2 == 3) {
            return new f38();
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
