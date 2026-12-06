package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ot5 extends t74 implements kt5 {
    public final String a;
    public final String b;
    public final u74 c;
    public boolean d;
    public int e = -1;
    public int f;
    public jt5 g;
    public int h;
    public final /* synthetic */ pt5 i;

    public ot5(pt5 pt5Var, String str, String str2, u74 u74Var) {
        this.i = pt5Var;
        this.a = str;
        this.b = str2;
        this.c = u74Var;
    }

    @Override // defpackage.kt5
    public final int a() {
        return this.h;
    }

    @Override // defpackage.kt5
    public final void b(jt5 jt5Var) {
        this.g = jt5Var;
        int i = jt5Var.e;
        jt5Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        bundle.putParcelable("routeControllerOptions", this.c.a);
        int i2 = jt5Var.d;
        jt5Var.d = i2 + 1;
        jt5Var.b(3, i2, i, null, bundle);
        this.h = i;
        if (this.d) {
            jt5Var.a(i);
            int i3 = this.e;
            if (i3 >= 0) {
                jt5Var.c(this.h, i3);
                this.e = -1;
            }
            int i4 = this.f;
            if (i4 != 0) {
                jt5Var.d(this.h, i4);
                this.f = 0;
            }
        }
    }

    @Override // defpackage.kt5
    public final void c() {
        jt5 jt5Var = this.g;
        if (jt5Var != null) {
            int i = this.h;
            int i2 = jt5Var.d;
            jt5Var.d = i2 + 1;
            jt5Var.b(4, i2, i, null, null);
            this.g = null;
            this.h = 0;
        }
    }

    @Override // defpackage.t74
    public final void d() {
        pt5 pt5Var = this.i;
        pt5Var.k.remove(this);
        c();
        pt5Var.l();
    }

    @Override // defpackage.t74
    public final void e() {
        this.d = true;
        jt5 jt5Var = this.g;
        if (jt5Var != null) {
            jt5Var.a(this.h);
        }
    }

    @Override // defpackage.t74
    public final void f(int i) {
        jt5 jt5Var = this.g;
        if (jt5Var != null) {
            jt5Var.c(this.h, i);
        } else {
            this.e = i;
            this.f = 0;
        }
    }

    @Override // defpackage.t74
    public final void g() {
        h(0);
    }

    @Override // defpackage.t74
    public final void h(int i) {
        this.d = false;
        jt5 jt5Var = this.g;
        if (jt5Var != null) {
            int i2 = this.h;
            Bundle bundle = new Bundle();
            bundle.putInt("unselectReason", i);
            int i3 = jt5Var.d;
            jt5Var.d = i3 + 1;
            jt5Var.b(6, i3, i2, null, bundle);
        }
    }

    @Override // defpackage.t74
    public final void i(int i) {
        jt5 jt5Var = this.g;
        if (jt5Var != null) {
            jt5Var.d(this.h, i);
        } else {
            this.f += i;
        }
    }
}
