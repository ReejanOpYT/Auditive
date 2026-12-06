package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ya4 implements xy1 {
    public final xy1 a;
    public final pd7 b;

    public ya4(xy1 xy1Var, pd7 pd7Var) {
        this.a = xy1Var;
        this.b = pd7Var;
    }

    @Override // defpackage.xy1
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // defpackage.xy1
    public final void b(long j, long j2, long j3, List list, i34[] i34VarArr) {
        this.a.b(j, j2, j3, list, i34VarArr);
    }

    @Override // defpackage.xy1
    public final pd7 c() {
        return this.b;
    }

    @Override // defpackage.xy1
    public final int d() {
        return this.a.d();
    }

    @Override // defpackage.xy1
    public final int e(pc2 pc2Var) {
        return this.a.e(pc2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ya4)) {
            return false;
        }
        ya4 ya4Var = (ya4) obj;
        return this.a.equals(ya4Var.a) && this.b.equals(ya4Var.b);
    }

    @Override // defpackage.xy1
    public final boolean f(long j, ik0 ik0Var, List list) {
        return this.a.f(j, ik0Var, list);
    }

    @Override // defpackage.xy1
    public final void g(boolean z) {
        this.a.g(z);
    }

    @Override // defpackage.xy1
    public final pc2 h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + 527) * 31);
    }

    @Override // defpackage.xy1
    public final void i() {
        this.a.i();
    }

    @Override // defpackage.xy1
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // defpackage.xy1
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // defpackage.xy1
    public final void l() {
        this.a.l();
    }

    @Override // defpackage.xy1
    public final int length() {
        return this.a.length();
    }

    @Override // defpackage.xy1
    public final int m() {
        return this.a.m();
    }

    @Override // defpackage.xy1
    public final pc2 n() {
        return this.a.n();
    }

    @Override // defpackage.xy1
    public final int o() {
        return this.a.o();
    }

    @Override // defpackage.xy1
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // defpackage.xy1
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // defpackage.xy1
    public final Object r() {
        return this.a.r();
    }

    @Override // defpackage.xy1
    public final void s() {
        this.a.s();
    }

    @Override // defpackage.xy1
    public final void t() {
        this.a.t();
    }

    @Override // defpackage.xy1
    public final int u(int i) {
        return this.a.u(i);
    }
}
