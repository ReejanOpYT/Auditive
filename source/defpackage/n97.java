package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n97 implements x06 {
    public final x06 i;
    public final long m;

    public n97(x06 x06Var, long j) {
        this.i = x06Var;
        this.m = j;
    }

    @Override // defpackage.x06
    public final void b() {
        this.i.b();
    }

    @Override // defpackage.x06
    public final boolean c() {
        return this.i.c();
    }

    @Override // defpackage.x06
    public final int e(long j) {
        return this.i.e(j - this.m);
    }

    @Override // defpackage.x06
    public final int f(m71 m71Var, q51 q51Var, int i) {
        int iF = this.i.f(m71Var, q51Var, i);
        if (iF == -4) {
            q51Var.r += this.m;
        }
        return iF;
    }
}
