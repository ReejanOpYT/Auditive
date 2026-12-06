package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y23 implements f76 {
    public final long a;
    public final wt3 b;
    public final wt3 c;
    public long d;

    public y23(long j, long j2, long j3) {
        this.d = j;
        this.a = j3;
        wt3 wt3Var = new wt3((byte) 0);
        this.b = wt3Var;
        wt3 wt3Var2 = new wt3((byte) 0);
        this.c = wt3Var2;
        wt3Var.a(0L);
        wt3Var2.a(j2);
    }

    public final boolean a(long j) {
        wt3 wt3Var = this.b;
        return j - wt3Var.c(wt3Var.b - 1) < 100000;
    }

    @Override // defpackage.f76
    public final long b(long j) {
        return this.b.c(nl7.c(this.c, j));
    }

    @Override // defpackage.f76
    public final long c() {
        return this.a;
    }

    @Override // defpackage.b76
    public final boolean e() {
        return true;
    }

    @Override // defpackage.b76
    public final a76 h(long j) {
        wt3 wt3Var = this.b;
        int iC = nl7.c(wt3Var, j);
        long jC = wt3Var.c(iC);
        wt3 wt3Var2 = this.c;
        d76 d76Var = new d76(jC, wt3Var2.c(iC));
        if (jC == j || iC == wt3Var.b - 1) {
            return new a76(d76Var, d76Var);
        }
        int i = iC + 1;
        return new a76(d76Var, new d76(wt3Var.c(i), wt3Var2.c(i)));
    }

    @Override // defpackage.b76
    public final long i() {
        return this.d;
    }
}
