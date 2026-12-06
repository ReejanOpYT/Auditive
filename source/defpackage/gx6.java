package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gx6 extends r51 implements ax6 {
    public ax6 q;
    public long r;

    @Override // defpackage.ax6
    public final int c(long j) {
        ax6 ax6Var = this.q;
        ax6Var.getClass();
        return ax6Var.c(j - this.r);
    }

    @Override // defpackage.ax6
    public final long f(int i) {
        ax6 ax6Var = this.q;
        ax6Var.getClass();
        return ax6Var.f(i) + this.r;
    }

    @Override // defpackage.ax6
    public final List i(long j) {
        ax6 ax6Var = this.q;
        ax6Var.getClass();
        return ax6Var.i(j - this.r);
    }

    @Override // defpackage.ax6
    public final int k() {
        ax6 ax6Var = this.q;
        ax6Var.getClass();
        return ax6Var.k();
    }

    @Override // defpackage.r51
    public final void o() {
        this.m = 0;
        this.n = 0L;
        this.o = 0;
        this.p = false;
        this.q = null;
    }
}
