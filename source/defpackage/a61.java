package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a61 implements y85, y84, yp1 {
    public final qz6 i;
    public final s97 m;
    public final t97 n;
    public final vn o;
    public final SparseArray p;
    public kq3 q;
    public oy1 r;
    public wz6 s;
    public boolean t;

    public a61(qz6 qz6Var) {
        qz6Var.getClass();
        this.i = qz6Var;
        int i = nl7.a;
        Looper looperMyLooper = Looper.myLooper();
        this.q = new kq3(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, qz6Var, new lo0((byte) 12));
        s97 s97Var = new s97();
        this.m = s97Var;
        this.n = new t97();
        this.o = new vn(s97Var);
        this.p = new SparseArray();
    }

    @Override // defpackage.y85
    public final void A(int i) {
        oy1 oy1Var = this.r;
        oy1Var.getClass();
        vn vnVar = this.o;
        vnVar.e = vn.h(oy1Var, (m23) vnVar.c, (u84) vnVar.f, (s97) vnVar.b);
        vnVar.u(oy1Var.o());
        qa qaVarN = N();
        S(qaVarN, 0, new lo0(qaVarN, i));
    }

    @Override // defpackage.y85
    public final void B(l54 l54Var) {
        S(N(), 14, new lo0((byte) 10));
    }

    @Override // defpackage.yp1
    public final void C(int i, u84 u84Var) {
        S(Q(i, u84Var), 1026, new lo0((byte) 10));
    }

    @Override // defpackage.yp1
    public final void D(int i, u84 u84Var) {
        S(Q(i, u84Var), 1023, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void E(List list) {
        qa qaVarN = N();
        S(qaVarN, 27, new z51(qaVarN, list));
    }

    @Override // defpackage.y85
    public final void F(oy1 oy1Var, x85 x85Var) {
    }

    @Override // defpackage.y85
    public final void G(int i, boolean z) {
        S(N(), -1, new lo0((byte) 10));
    }

    @Override // defpackage.yp1
    public final void H(int i, u84 u84Var) {
        S(Q(i, u84Var), 1027, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void I(p85 p85Var) {
        S(N(), 12, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void J(w85 w85Var) {
        S(N(), 13, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void K(ob4 ob4Var) {
        S(N(), 28, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void L(int i, int i2) {
        S(R(), 24, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void M(boolean z) {
        S(N(), 7, new lo0((byte) 10));
    }

    public final qa N() {
        return O((u84) this.o.e);
    }

    public final qa O(u84 u84Var) {
        this.r.getClass();
        u97 u97Var = u84Var == null ? null : (u97) ((wt5) this.o.d).get(u84Var);
        if (u84Var != null && u97Var != null) {
            return P(u97Var, u97Var.g(u84Var.a, this.m).n, u84Var);
        }
        int iL = this.r.l();
        u97 u97VarO = this.r.o();
        if (iL >= u97VarO.o()) {
            u97VarO = u97.i;
        }
        return P(u97VarO, iL, null);
    }

    public final qa P(u97 u97Var, int i, u84 u84Var) {
        u84 u84Var2 = u97Var.p() ? null : u84Var;
        this.i.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = u97Var.equals(this.r.o()) && i == this.r.l();
        long jU = 0;
        if (u84Var2 == null || !u84Var2.b()) {
            if (z) {
                oy1 oy1Var = this.r;
                oy1Var.g0();
                jU = oy1Var.h(oy1Var.a0);
            } else if (!u97Var.p()) {
                jU = nl7.U(u97Var.m(i, this.n, 0L).x);
            }
        } else if (z && this.r.i() == u84Var2.b && this.r.j() == u84Var2.c) {
            jU = this.r.m();
        }
        long j = jU;
        u84 u84Var3 = (u84) this.o.e;
        u97 u97VarO = this.r.o();
        int iL = this.r.l();
        long jM = this.r.m();
        oy1 oy1Var2 = this.r;
        oy1Var2.g0();
        return new qa(jElapsedRealtime, u97Var, i, u84Var2, j, u97VarO, iL, u84Var3, jM, nl7.U(oy1Var2.a0.q));
    }

    public final qa Q(int i, u84 u84Var) {
        this.r.getClass();
        if (u84Var != null) {
            return ((u97) ((wt5) this.o.d).get(u84Var)) != null ? O(u84Var) : P(u97.i, i, u84Var);
        }
        u97 u97VarO = this.r.o();
        if (i >= u97VarO.o()) {
            u97VarO = u97.i;
        }
        return P(u97VarO, i, null);
    }

    public final qa R() {
        return O((u84) this.o.g);
    }

    public final void S(qa qaVar, int i, hq3 hq3Var) {
        this.p.put(i, qaVar);
        this.q.f(i, hq3Var);
    }

    public final void T(oy1 oy1Var, Looper looper) {
        byte b = 1;
        l5.j(this.r == null || ((m23) this.o.c).isEmpty());
        oy1Var.getClass();
        this.r = oy1Var;
        this.s = this.i.a(looper, null);
        kq3 kq3Var = this.q;
        this.q = new kq3((CopyOnWriteArraySet) kq3Var.f, looper, (qz6) kq3Var.c, new y51(this, oy1Var, b), kq3Var.b);
    }

    @Override // defpackage.y85
    public final void a(io7 io7Var) {
        qa qaVarR = R();
        S(qaVarR, 25, new w51(qaVarR, io7Var));
    }

    @Override // defpackage.y85
    public final void b(n85 n85Var) {
        u84 u84Var;
        qa qaVarN = (!(n85Var instanceof zx1) || (u84Var = ((zx1) n85Var).s) == null) ? N() : O(u84Var);
        S(qaVarN, 10, new s5(qaVarN, (Object) n85Var, (byte) 6));
    }

    @Override // defpackage.y85
    public final void c(int i) {
        S(N(), 8, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void d(boolean z) {
        S(R(), 23, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void e(int i) {
        S(N(), 6, new lo0((byte) 10));
    }

    @Override // defpackage.yp1
    public final void f(int i, u84 u84Var, Exception exc) {
        S(Q(i, u84Var), 1024, new lo0((byte) 10));
    }

    @Override // defpackage.y84
    public final void g(int i, u84 u84Var, h54 h54Var) {
        qa qaVarQ = Q(i, u84Var);
        S(qaVarQ, 1004, new y51((Object) qaVarQ, (Object) h54Var, (byte) 0));
    }

    @Override // defpackage.y84
    public final void h(int i, u84 u84Var, h54 h54Var) {
        S(Q(i, u84Var), 1005, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void i(tw twVar) {
        S(R(), 20, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void j(ge7 ge7Var) {
        S(N(), 19, new lo0((byte) 10));
    }

    @Override // defpackage.yp1
    public final void k(int i, u84 u84Var, int i2) {
        qa qaVarQ = Q(i, u84Var);
        S(qaVarQ, 1022, new lo0(qaVarQ, i2));
    }

    @Override // defpackage.y85
    public final void l(boolean z) {
        S(N(), 3, new lo0((byte) 10));
    }

    @Override // defpackage.y84
    public final void m(int i, u84 u84Var, sq3 sq3Var, h54 h54Var) {
        S(Q(i, u84Var), 1000, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void n(int i, boolean z) {
        S(N(), 5, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void o(float f) {
        S(R(), 22, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void p(int i, e54 e54Var) {
        S(N(), 1, new lo0((byte) 10));
    }

    @Override // defpackage.y84
    public final void q(int i, u84 u84Var, sq3 sq3Var, h54 h54Var) {
        S(Q(i, u84Var), 1002, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void r(int i) {
        S(N(), 4, new lo0((byte) 10));
    }

    @Override // defpackage.y84
    public final void s(int i, u84 u84Var, sq3 sq3Var, h54 h54Var) {
        S(Q(i, u84Var), 1001, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void t(boolean z) {
        S(N(), 9, new lo0((byte) 10));
    }

    @Override // defpackage.y84
    public final void u(int i, u84 u84Var, sq3 sq3Var, h54 h54Var, IOException iOException, boolean z) {
        qa qaVarQ = Q(i, u84Var);
        S(qaVarQ, 1003, new s5(qaVarQ, sq3Var, h54Var, iOException, z));
    }

    @Override // defpackage.y85
    public final void v(w11 w11Var) {
        S(N(), 27, new lo0((byte) 10));
    }

    @Override // defpackage.yp1
    public final void w(int i, u84 u84Var) {
        S(Q(i, u84Var), 1025, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void x(oe7 oe7Var) {
        S(N(), 2, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void y(n85 n85Var) {
        u84 u84Var;
        S((!(n85Var instanceof zx1) || (u84Var = ((zx1) n85Var).s) == null) ? N() : O(u84Var), 10, new lo0((byte) 10));
    }

    @Override // defpackage.y85
    public final void z(int i, z85 z85Var, z85 z85Var2) {
        if (i == 1) {
            this.t = false;
        }
        oy1 oy1Var = this.r;
        oy1Var.getClass();
        vn vnVar = this.o;
        vnVar.e = vn.h(oy1Var, (m23) vnVar.c, (u84) vnVar.f, (s97) vnVar.b);
        qa qaVarN = N();
        S(qaVarN, 11, new v51(qaVarN, i, z85Var, z85Var2));
    }
}
