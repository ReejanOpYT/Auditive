package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y20 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final ie2 c = new ie2(new CopyOnWriteArrayList(), 0, (u84) null);
    public final xp1 d = new xp1();
    public Looper e;
    public u97 f;
    public dc5 g;

    public boolean a(e54 e54Var) {
        return false;
    }

    public final ie2 b(u84 u84Var) {
        return new ie2((CopyOnWriteArrayList) this.c.o, 0, u84Var);
    }

    public abstract p54 c(u84 u84Var, zk0 zk0Var, long j);

    public final void d(v84 v84Var) {
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(v84Var);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        e();
    }

    public void e() {
    }

    public final void f(v84 v84Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(v84Var);
        if (zIsEmpty) {
            g();
        }
    }

    public void g() {
    }

    public u97 h() {
        return null;
    }

    public abstract e54 i();

    public boolean j() {
        return true;
    }

    public void k() {
    }

    public final void l(v84 v84Var, n61 n61Var, dc5 dc5Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        l5.f(looper == null || looper == looperMyLooper);
        this.g = dc5Var;
        u97 u97Var = this.f;
        this.a.add(v84Var);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(v84Var);
            m(n61Var);
        } else if (u97Var != null) {
            f(v84Var);
            v84Var.a(this, u97Var);
        }
    }

    public abstract void m(n61 n61Var);

    public final void n(u97 u97Var) {
        this.f = u97Var;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((v84) it.next()).a(this, u97Var);
        }
    }

    public void o(p54 p54Var) {
        fr2 fr2Var = (fr2) p54Var;
        fr2Var.m.p.remove(fr2Var);
        for (zr2 zr2Var : fr2Var.E) {
            if (zr2Var.O) {
                for (yr2 yr2Var : zr2Var.G) {
                    yr2Var.g();
                    up1 up1Var = yr2Var.h;
                    if (up1Var != null) {
                        up1Var.d(yr2Var.e);
                        yr2Var.h = null;
                        yr2Var.g = null;
                    }
                }
            }
            zr2Var.u.n0(zr2Var);
            zr2Var.C.removeCallbacksAndMessages(null);
            zr2Var.S = true;
            zr2Var.D.clear();
        }
        fr2Var.B = null;
    }

    public final void p(v84 v84Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(v84Var);
        if (!arrayList.isEmpty()) {
            d(v84Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        q();
    }

    public void q() {
    }

    public final void r(yp1 yp1Var) {
        CopyOnWriteArrayList<wp1> copyOnWriteArrayList = this.d.c;
        for (wp1 wp1Var : copyOnWriteArrayList) {
            if (wp1Var.b == yp1Var) {
                copyOnWriteArrayList.remove(wp1Var);
            }
        }
    }

    public final void s(y84 y84Var) {
        CopyOnWriteArrayList<x84> copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.o;
        for (x84 x84Var : copyOnWriteArrayList) {
            if (x84Var.b == y84Var) {
                copyOnWriteArrayList.remove(x84Var);
            }
        }
    }

    public void t(e54 e54Var) {
    }
}
