package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class p90 implements ae7 {
    public final int a;
    public final pc2 b;
    public final sq1 c = new sq1();
    public pc2 d;
    public ae7 e;
    public long f;

    public p90(int i, int i2, pc2 pc2Var) {
        this.a = i2;
        this.b = pc2Var;
    }

    @Override // defpackage.ae7
    public final void a(long j, int i, int i2, int i3, zd7 zd7Var) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        ae7 ae7Var = this.e;
        int i4 = nl7.a;
        ae7Var.a(j, i, i2, i3, zd7Var);
    }

    @Override // defpackage.ae7
    public final void b(y35 y35Var, int i, int i2) {
        ae7 ae7Var = this.e;
        int i3 = nl7.a;
        ae7Var.b(y35Var, i, 0);
    }

    @Override // defpackage.ae7
    public final int c(q31 q31Var, int i, boolean z) {
        ae7 ae7Var = this.e;
        int i2 = nl7.a;
        return ae7Var.c(q31Var, i, z);
    }

    @Override // defpackage.ae7
    public final void d(pc2 pc2Var) {
        pc2 pc2Var2 = this.b;
        if (pc2Var2 != null) {
            pc2Var = pc2Var.c(pc2Var2);
        }
        this.d = pc2Var;
        ae7 ae7Var = this.e;
        int i = nl7.a;
        ae7Var.d(pc2Var);
    }
}
