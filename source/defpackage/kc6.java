package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kc6 extends b1 {
    public final boolean i(Object obj) {
        if (obj == null) {
            obj = b1.r;
        }
        if (!b1.q.i(this, null, obj)) {
            return false;
        }
        b1.c(this);
        return true;
    }

    public final boolean j(Throwable th) {
        if (!b1.q.i(this, null, new o0(th))) {
            return false;
        }
        b1.c(this);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public final boolean k(zp3 zp3Var) {
        o0 o0Var;
        zp3Var.getClass();
        Object obj = this.i;
        if (obj != null) {
            if (obj instanceof l0) {
                zp3Var.cancel(((l0) obj).a);
            }
        } else if (zp3Var.isDone()) {
            if (b1.q.i(this, null, b1.f(zp3Var))) {
                b1.c(this);
                return true;
            }
        } else {
            t0 t0Var = new t0(this, zp3Var);
            if (b1.q.i(this, null, t0Var)) {
                try {
                    zp3Var.a(t0Var, de1.i);
                    return true;
                } catch (Throwable th) {
                    try {
                        o0Var = new o0(th);
                    } catch (Throwable unused) {
                        o0Var = o0.b;
                    }
                    b1.q.i(this, t0Var, o0Var);
                    return true;
                }
            }
            obj = this.i;
            if (obj instanceof l0) {
                zp3Var.cancel(((l0) obj).a);
            }
        }
        return false;
    }
}
