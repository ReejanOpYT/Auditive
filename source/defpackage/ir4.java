package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ir4 extends wp6 {
    public final sf2 e;
    public final wp6 f;

    public ir4(long j, aq6 aq6Var, sf2 sf2Var, wp6 wp6Var) {
        super(j, aq6Var);
        this.e = sf2Var;
        this.f = wp6Var;
        wp6Var.k();
    }

    @Override // defpackage.wp6
    public final void c() {
        wp6 wp6Var = this.f;
        if (this.c) {
            return;
        }
        if (this.b != wp6Var.g()) {
            a();
        }
        wp6Var.l();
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
    public final wp6 u(sf2 sf2Var) {
        return new ir4(this.b, this.a, bq6.i(sf2Var, this.e, true), this.f);
    }
}
