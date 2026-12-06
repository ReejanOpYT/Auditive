package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n27 {
    public final sc0 a;

    public n27() {
        sc0 sc0Var = new sc0();
        sc0Var.m = new Object();
        sc0Var.n = new vw();
        this.a = sc0Var;
    }

    public final void a(Exception exc) {
        sc0 sc0Var = this.a;
        synchronized (sc0Var.m) {
            sc0Var.u();
            sc0Var.i = true;
            sc0Var.p = exc;
        }
        ((vw) sc0Var.n).h(sc0Var);
    }

    public final void b(Object obj) {
        sc0 sc0Var = this.a;
        synchronized (sc0Var.m) {
            sc0Var.u();
            sc0Var.i = true;
            sc0Var.o = obj;
        }
        ((vw) sc0Var.n).h(sc0Var);
    }

    public final void c(Exception exc) {
        sc0 sc0Var = this.a;
        fd1.p(exc, "Exception must not be null");
        synchronized (sc0Var.m) {
            try {
                if (sc0Var.i) {
                    return;
                }
                sc0Var.i = true;
                sc0Var.p = exc;
                ((vw) sc0Var.n).h(sc0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Boolean bool) {
        sc0 sc0Var = this.a;
        synchronized (sc0Var.m) {
            try {
                if (sc0Var.i) {
                    return;
                }
                sc0Var.i = true;
                sc0Var.o = bool;
                ((vw) sc0Var.n).h(sc0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
