package defpackage;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nt5 extends s74 implements kt5 {
    public final String f;
    public final u74 g;
    public String h;
    public String i;
    public boolean j;
    public int l;
    public jt5 m;
    public final /* synthetic */ pt5 o;
    public int k = -1;
    public int n = -1;

    public nt5(pt5 pt5Var, String str, u74 u74Var) {
        this.o = pt5Var;
        this.f = str;
        this.g = u74Var;
    }

    @Override // defpackage.kt5
    public final int a() {
        return this.n;
    }

    @Override // defpackage.kt5
    public final void b(jt5 jt5Var) {
        mt5 mt5Var = new mt5(this);
        this.m = jt5Var;
        int i = jt5Var.e;
        jt5Var.e = i + 1;
        int i2 = jt5Var.d;
        jt5Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        bundle.putParcelable("routeControllerOptions", this.g.a);
        jt5Var.b(11, i2, i, null, bundle);
        jt5Var.h.put(i2, mt5Var);
        this.n = i;
        if (this.j) {
            jt5Var.a(i);
            int i3 = this.k;
            if (i3 >= 0) {
                jt5Var.c(this.n, i3);
                this.k = -1;
            }
            int i4 = this.l;
            if (i4 != 0) {
                jt5Var.d(this.n, i4);
                this.l = 0;
            }
        }
    }

    @Override // defpackage.kt5
    public final void c() {
        jt5 jt5Var = this.m;
        if (jt5Var != null) {
            int i = this.n;
            int i2 = jt5Var.d;
            jt5Var.d = i2 + 1;
            jt5Var.b(4, i2, i, null, null);
            this.m = null;
            this.n = 0;
        }
    }

    @Override // defpackage.t74
    public final void d() {
        pt5 pt5Var = this.o;
        pt5Var.k.remove(this);
        c();
        pt5Var.l();
    }

    @Override // defpackage.t74
    public final void e() {
        this.j = true;
        jt5 jt5Var = this.m;
        if (jt5Var != null) {
            jt5Var.a(this.n);
        }
    }

    @Override // defpackage.t74
    public final void f(int i) {
        jt5 jt5Var = this.m;
        if (jt5Var != null) {
            jt5Var.c(this.n, i);
        } else {
            this.k = i;
            this.l = 0;
        }
    }

    @Override // defpackage.t74
    public final void g() {
        h(0);
    }

    @Override // defpackage.t74
    public final void h(int i) {
        this.j = false;
        jt5 jt5Var = this.m;
        if (jt5Var != null) {
            int i2 = this.n;
            Bundle bundle = new Bundle();
            bundle.putInt("unselectReason", i);
            int i3 = jt5Var.d;
            jt5Var.d = i3 + 1;
            jt5Var.b(6, i3, i2, null, bundle);
        }
    }

    @Override // defpackage.t74
    public final void i(int i) {
        jt5 jt5Var = this.m;
        if (jt5Var != null) {
            jt5Var.d(this.n, i);
        } else {
            this.l += i;
        }
    }

    @Override // defpackage.s74
    public final String j() {
        return this.h;
    }

    @Override // defpackage.s74
    public final String k() {
        return this.i;
    }

    @Override // defpackage.s74
    public final void m(String str) {
        jt5 jt5Var = this.m;
        if (jt5Var != null) {
            int i = this.n;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = jt5Var.d;
            jt5Var.d = i2 + 1;
            jt5Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // defpackage.s74
    public final void n(String str) {
        jt5 jt5Var = this.m;
        if (jt5Var != null) {
            int i = this.n;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = jt5Var.d;
            jt5Var.d = i2 + 1;
            jt5Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // defpackage.s74
    public final void o(ArrayList arrayList) {
        jt5 jt5Var = this.m;
        if (jt5Var != null) {
            int i = this.n;
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(arrayList));
            int i2 = jt5Var.d;
            jt5Var.d = i2 + 1;
            jt5Var.b(14, i2, i, null, bundle);
        }
    }
}
