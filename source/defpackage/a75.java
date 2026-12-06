package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a75 {
    public int i;
    public int m;
    public long n = 0;
    public long o = b75.b;
    public long p = 0;

    public abstract int d0(ja jaVar);

    public int e0() {
        return (int) (this.n & 4294967295L);
    }

    public int g0() {
        return (int) (this.n >> 32);
    }

    public final void j0() {
        this.i = zc1.m((int) (this.n >> 32), dw0.j(this.o), dw0.h(this.o));
        int iM = zc1.m((int) (this.n & 4294967295L), dw0.i(this.o), dw0.g(this.o));
        this.m = iM;
        int i = this.i;
        long j = this.n;
        this.p = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iM - ((int) (j & 4294967295L))) / 2)));
    }

    public abstract void k0(long j, float f, sf2 sf2Var);

    public void l0(long j, float f, tn2 tn2Var) {
        k0(j, f, null);
    }

    public final void m0(long j) {
        if (j83.a(this.n, j)) {
            return;
        }
        this.n = j;
        j0();
    }

    public final void n0(long j) {
        if (dw0.b(this.o, j)) {
            return;
        }
        this.o = j;
        j0();
    }

    public Object x() {
        return null;
    }
}
