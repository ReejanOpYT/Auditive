package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ty6 extends u65 {
    public final List m;
    public final sy6 n;
    public Object o;
    public final cy0[] p;
    public int q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty6(Object obj, Object obj2, List list) {
        super(obj2);
        obj.getClass();
        obj2.getClass();
        list.getClass();
        this.m = list;
        this.n = new sy6(this);
        this.o = obj;
        this.p = new cy0[list.size()];
        this.q = -1;
    }

    @Override // defpackage.u65
    public final Object a(Object obj, dy0 dy0Var) {
        this.r = 0;
        if (this.m.size() == 0) {
            return obj;
        }
        obj.getClass();
        this.o = obj;
        if (this.q < 0) {
            return c(dy0Var);
        }
        ed0.l("Already started");
        return null;
    }

    @Override // defpackage.u65
    public final Object b() {
        return this.o;
    }

    @Override // defpackage.u65
    public final Object c(cy0 cy0Var) {
        Object obj;
        int i = this.r;
        int size = this.m.size();
        vz0 vz0Var = vz0.i;
        if (i == size) {
            obj = this.o;
        } else {
            cy0Var.getClass();
            int i2 = this.q + 1;
            this.q = i2;
            cy0[] cy0VarArr = this.p;
            cy0VarArr[i2] = cy0Var;
            if (e(true)) {
                int i3 = this.q;
                if (i3 < 0) {
                    ed0.l("No more continuations to resume");
                    return null;
                }
                this.q = i3 - 1;
                cy0VarArr[i3] = null;
                obj = this.o;
            } else {
                obj = vz0Var;
            }
        }
        if (obj == vz0Var) {
            cy0Var.getClass();
        }
        return obj;
    }

    @Override // defpackage.u65
    public final Object d(cy0 cy0Var, Object obj) {
        obj.getClass();
        this.o = obj;
        return c(cy0Var);
    }

    public final boolean e(boolean z) {
        ig2 ig2Var;
        Object obj;
        sy6 sy6Var;
        do {
            int i = this.r;
            List list = this.m;
            if (i == list.size()) {
                if (z) {
                    return true;
                }
                f(this.o);
                return false;
            }
            this.r = i + 1;
            ig2Var = (ig2) list.get(i);
            try {
                obj = this.o;
                sy6Var = this.n;
                ig2Var.getClass();
                obj.getClass();
                sy6Var.getClass();
                kh7.f(3, ig2Var);
            } catch (Throwable th) {
                f(new dx5(th));
                return false;
            }
        } while (ig2Var.invoke(this, obj, sy6Var) != vz0.i);
        return false;
    }

    public final void f(Object obj) {
        int i = this.q;
        if (i < 0) {
            ed0.l("No more continuations to resume");
            return;
        }
        cy0[] cy0VarArr = this.p;
        cy0 cy0VarI = cy0VarArr[i];
        cy0VarI.getClass();
        int i2 = this.q;
        this.q = i2 - 1;
        cy0VarArr[i2] = null;
        nz0 nz0Var = (nz0) cy0VarI.getContext().T(nn2.s);
        if (!(nz0Var instanceof nz0) || nz0Var.g0(cy0VarI.getContext())) {
            cy0VarI = zc1.I(cy0VarI);
        }
        Throwable thA = ex5.a(obj);
        if (thA == null) {
            cy0VarI.resumeWith(obj);
        } else {
            try {
                thA.getCause();
            } catch (Throwable unused) {
            }
            cy0VarI.resumeWith(new dx5(thA));
        }
    }

    @Override // defpackage.uz0
    public final lz0 getCoroutineContext() {
        return this.n.getContext();
    }
}
