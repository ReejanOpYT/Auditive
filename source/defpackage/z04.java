package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z04 extends mv7 {
    public final boolean l;
    public final t97 m;
    public final s97 n;
    public x04 o;
    public w04 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public z04(y20 y20Var, boolean z) {
        super(y20Var);
        this.l = z && y20Var.j();
        this.m = new t97();
        this.n = new s97();
        u97 u97VarH = y20Var.h();
        if (u97VarH == null) {
            this.o = new x04(new y04(y20Var.i()), t97.C, x04.p);
        } else {
            this.o = new x04(u97VarH, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.mv7
    public final void A(u97 u97Var) {
        long j;
        x04 x04Var;
        u84 u84VarA;
        x04 x04Var2;
        if (this.r) {
            x04 x04Var3 = this.o;
            this.o = new x04(u97Var, x04Var3.n, x04Var3.o);
            w04 w04Var = this.p;
            if (w04Var != null) {
                E(w04Var.r);
            }
        } else {
            if (!u97Var.p()) {
                t97 t97Var = this.m;
                u97Var.n(0, t97Var);
                long j2 = t97Var.x;
                Object obj = t97Var.i;
                w04 w04Var2 = this.p;
                s97 s97Var = this.n;
                if (w04Var2 != null) {
                    long j3 = w04Var2.m;
                    this.o.g(w04Var2.i.a, s97Var);
                    long j4 = s97Var.p + j3;
                    this.o.m(0, t97Var, 0L);
                    if (j4 != t97Var.x) {
                        j = j4;
                    } else {
                        j = j2;
                    }
                } else {
                    j = j2;
                }
                Pair pairI = u97Var.i(t97Var, s97Var, 0, j);
                Object obj2 = pairI.first;
                long jLongValue = ((Long) pairI.second).longValue();
                if (this.s) {
                    x04 x04Var4 = this.o;
                    x04Var = new x04(u97Var, x04Var4.n, x04Var4.o);
                } else {
                    x04Var = new x04(u97Var, obj, obj2);
                }
                this.o = x04Var;
                w04 w04Var3 = this.p;
                if (w04Var3 != null) {
                    E(jLongValue);
                    u84 u84Var = w04Var3.i;
                    Object obj3 = u84Var.a;
                    if (this.o.o != null && obj3.equals(x04.p)) {
                        obj3 = this.o.o;
                    }
                    u84VarA = u84Var.a(obj3);
                }
                this.s = true;
                this.r = true;
                n(this.o);
                if (u84VarA != null) {
                    w04 w04Var4 = this.p;
                    w04Var4.getClass();
                    w04Var4.c(u84VarA);
                }
            }
            if (this.s) {
                x04 x04Var5 = this.o;
                x04Var2 = new x04(u97Var, x04Var5.n, x04Var5.o);
            } else {
                x04Var2 = new x04(u97Var, t97.C, x04.p);
            }
            this.o = x04Var2;
        }
        u84VarA = null;
        this.s = true;
        this.r = true;
        n(this.o);
        if (u84VarA != null) {
            w04 w04Var5 = this.p;
            w04Var5.getClass();
            w04Var5.c(u84VarA);
        }
    }

    @Override // defpackage.mv7
    public final void C() {
        if (this.l) {
            return;
        }
        this.q = true;
        B();
    }

    @Override // defpackage.y20
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final w04 c(u84 u84Var, zk0 zk0Var, long j) {
        w04 w04Var = new w04(u84Var, zk0Var, j);
        l5.j(w04Var.o == null);
        w04Var.o = this.k;
        if (!this.r) {
            this.p = w04Var;
            if (!this.q) {
                this.q = true;
                B();
            }
            return w04Var;
        }
        Object obj = u84Var.a;
        if (this.o.o != null && obj.equals(x04.p)) {
            obj = this.o.o;
        }
        w04Var.c(u84Var.a(obj));
        return w04Var;
    }

    public final void E(long j) {
        w04 w04Var = this.p;
        int iB = this.o.b(w04Var.i.a);
        if (iB == -1) {
            return;
        }
        x04 x04Var = this.o;
        s97 s97Var = this.n;
        x04Var.f(iB, s97Var, false);
        long j2 = s97Var.o;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        w04Var.r = j;
    }

    @Override // defpackage.y20
    public final boolean a(e54 e54Var) {
        return this.k.a(e54Var);
    }

    @Override // defpackage.kt0, defpackage.y20
    public final void k() {
    }

    @Override // defpackage.y20
    public final void o(p54 p54Var) {
        w04 w04Var = (w04) p54Var;
        if (w04Var.p != null) {
            y20 y20Var = w04Var.o;
            y20Var.getClass();
            y20Var.o(w04Var.p);
        }
        if (p54Var == this.p) {
            this.p = null;
        }
    }

    @Override // defpackage.kt0, defpackage.y20
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // defpackage.mv7, defpackage.y20
    public final void t(e54 e54Var) {
        if (this.s) {
            x04 x04Var = this.o;
            this.o = new x04(new lg5(this.o.m, e54Var), x04Var.n, x04Var.o);
        } else {
            this.o = new x04(new y04(e54Var), t97.C, x04.p);
        }
        this.k.t(e54Var);
    }

    @Override // defpackage.mv7
    public final u84 z(u84 u84Var) {
        Object obj = u84Var.a;
        Object obj2 = this.o.o;
        if (obj2 != null && obj2.equals(obj)) {
            obj = x04.p;
        }
        return u84Var.a(obj);
    }
}
