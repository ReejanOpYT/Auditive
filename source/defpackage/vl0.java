package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class vl0 extends a0 {
    public nh5 H;
    public f33 I;

    public final void A0(boolean z) {
        if (z) {
            this.I = null;
        } else {
            this.H = null;
        }
        q0(z);
        this.x = "idle";
    }

    @Override // defpackage.n33
    public final void L(ie2 ie2Var, hh5 hh5Var) {
        ArrayList arrayList = (ArrayList) ie2Var.n;
        u0();
        if (this.s && this.w == null) {
            zl2 zl2Var = new zl2(this);
            j0(zl2Var);
            this.w = zl2Var;
        }
        if (hh5Var != hh5.m) {
            if (hh5Var == hh5.n) {
                if (this.I != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        f33 f33Var = (f33) arrayList.get(i);
                        if (f33Var.i && f33Var != this.I) {
                            A0(true);
                            break;
                        }
                    }
                }
                if (ua3.m(this.x, "recognized")) {
                    this.x = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.I == null) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (be1.G((f33) arrayList.get(i2))) {
                    f33 f33Var2 = (f33) arrayList.get(0);
                    f33Var2.i = true;
                    this.I = f33Var2;
                    if (this.s) {
                        this.x = "waiting";
                        s0(f33Var2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            f33 f33Var3 = (f33) arrayList.get(i3);
            if (f33Var3.i || !f33Var3.h || f33Var3.d) {
                float fG = ((xo7) f18.k(this, au0.t)).g();
                int size4 = arrayList.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    f33 f33Var4 = (f33) arrayList.get(i4);
                    long j = f33Var4.c;
                    f33 f33Var5 = this.I;
                    f33Var5.getClass();
                    boolean z = Math.abs(pv4.c(pv4.d(j, f33Var5.c))) > fG;
                    if (f33Var4.i || z) {
                        A0(true);
                        return;
                    }
                }
                return;
            }
        }
        ((f33) arrayList.get(0)).i = true;
        if (this.s) {
            this.x = "recognized";
            f33 f33Var6 = this.I;
            f33Var6.getClass();
            r0(f33Var6.c, true);
            y0();
        }
        this.I = null;
    }

    @Override // defpackage.n33
    public final void P() {
        A0(true);
    }

    @Override // defpackage.a0, defpackage.qh5
    public final void p(gh5 gh5Var, hh5 hh5Var, long j) {
        super.p(gh5Var, hh5Var, j);
        if (hh5Var != hh5.m) {
            if (hh5Var == hh5.n) {
                if (this.H != null) {
                    List list = gh5Var.a;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        nh5 nh5Var = (nh5) list.get(i);
                        if (nh5Var.c() && nh5Var != this.H) {
                            A0(false);
                            break;
                        }
                    }
                }
                if (ua3.m(this.x, "recognized")) {
                    this.x = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.H == null) {
            if (g27.e(gh5Var, true)) {
                nh5 nh5Var2 = (nh5) gh5Var.a.get(0);
                nh5Var2.a();
                this.H = nh5Var2;
                if (this.s) {
                    this.x = "waiting";
                    t0(nh5Var2);
                    return;
                }
                return;
            }
            return;
        }
        List list2 = gh5Var.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (!ob1.k((nh5) list2.get(i2))) {
                long jP0 = p0(j);
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    nh5 nh5Var3 = (nh5) list2.get(i3);
                    if (nh5Var3.c() || ob1.y(nh5Var3, j, jP0)) {
                        A0(false);
                        return;
                    }
                }
                return;
            }
        }
        ((nh5) list2.get(0)).a();
        if (this.s) {
            this.x = "recognized";
            nh5 nh5Var4 = this.H;
            nh5Var4.getClass();
            r0(nh5Var4.c, false);
            y0();
        }
        this.H = null;
    }

    @Override // defpackage.qh5
    public final void w() {
        wu2 wu2Var;
        rl4 rl4Var = this.n;
        if (rl4Var != null && (wu2Var = this.A) != null) {
            rl4Var.c(new xu2(wu2Var));
        }
        this.A = null;
        A0(false);
    }
}
