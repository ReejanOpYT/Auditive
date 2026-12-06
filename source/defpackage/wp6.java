package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wp6 {
    public aq6 a;
    public long b;
    public boolean c;
    public int d;

    public wp6(long j, aq6 aq6Var) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = aq6Var;
        this.b = j;
        gk6 gk6Var = bq6.a;
        if (j != 0) {
            aq6 aq6VarD = d();
            long j2 = aq6VarD.n;
            long[] jArr = aq6VarD.o;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = aq6VarD.m;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = aq6VarD.i;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = ((long) iNumberOfTrailingZeros) + j2;
            }
            synchronized (bq6.c) {
                iA = bq6.f.a(j);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void q(wp6 wp6Var) {
        bq6.b.I(wp6Var);
    }

    public final void a() {
        synchronized (bq6.c) {
            b();
            p();
        }
    }

    public void b() {
        bq6.d = bq6.d.b(g());
    }

    public abstract void c();

    public aq6 d() {
        return this.a;
    }

    public abstract sf2 e();

    public boolean f() {
        return false;
    }

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public sf2 i() {
        return null;
    }

    public final wp6 j() {
        q84 q84Var = bq6.b;
        wp6 wp6Var = (wp6) q84Var.w();
        q84Var.I(this);
        return wp6Var;
    }

    public void k() {
        o90.R();
        throw null;
    }

    public void l() {
        o90.R();
        throw null;
    }

    public void m() {
    }

    public void n(mu6 mu6Var) {
        gk6 gk6Var = bq6.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    public final void o() {
        int i = this.d;
        if (i >= 0) {
            bq6.t(i);
            this.d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(aq6 aq6Var) {
        this.a = aq6Var;
    }

    public void s(long j) {
        this.b = j;
    }

    public void t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract wp6 u(sf2 sf2Var);
}
