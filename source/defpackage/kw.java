package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kw implements jw {
    public final y35 i;
    public final int m;
    public final int n;
    public int o;
    public short p;

    public kw(fw fwVar) {
        y35 y35Var = fwVar.n;
        this.i = y35Var;
        y35Var.F(12);
        this.n = y35Var.x() & 255;
        this.m = y35Var.x();
    }

    @Override // defpackage.jw
    public final int b() {
        return -1;
    }

    @Override // defpackage.jw
    public final int k() {
        return this.m;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // defpackage.jw
    public final int l() {
        y35 y35Var = this.i;
        int i = this.n;
        if (i == 8) {
            return y35Var.u();
        }
        if (i == 16) {
            return y35Var.z();
        }
        int i2 = this.o;
        this.o = i2 + 1;
        if (i2 % 2 != 0) {
            return this.p & 15;
        }
        ?? U = y35Var.u();
        this.p = U;
        return (U & 240) >> 4;
    }
}
