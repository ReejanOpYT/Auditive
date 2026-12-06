package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qp5 extends wp6 {
    public final sf2 e;
    public int f;

    public qp5(long j, aq6 aq6Var, sf2 sf2Var) {
        super(j, aq6Var);
        this.e = sf2Var;
        this.f = 1;
    }

    @Override // defpackage.wp6
    public final void c() {
        if (this.c) {
            return;
        }
        l();
        this.c = true;
        synchronized (bq6.c) {
            o();
        }
    }

    @Override // defpackage.wp6
    public final sf2 e() {
        return this.e;
    }

    @Override // defpackage.wp6
    public final boolean f() {
        return true;
    }

    @Override // defpackage.wp6
    public final sf2 i() {
        return null;
    }

    @Override // defpackage.wp6
    public final void k() {
        this.f++;
    }

    @Override // defpackage.wp6
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
    }

    @Override // defpackage.wp6
    public final void m() {
    }

    @Override // defpackage.wp6
    public final void n(mu6 mu6Var) {
        gk6 gk6Var = bq6.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.wp6
    public final wp6 u(sf2 sf2Var) {
        bq6.v(this);
        return new ir4(this.b, this.a, bq6.i(sf2Var, this.e, true), this);
    }
}
