package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ks7 extends ns7 {
    public final WindowInsets.Builder c;

    public ks7(xs7 xs7Var) {
        super(xs7Var);
        WindowInsets windowInsetsB = xs7Var.b();
        this.c = windowInsetsB != null ? new WindowInsets.Builder(windowInsetsB) : new WindowInsets.Builder();
    }

    @Override // defpackage.ns7
    public xs7 b() {
        a();
        xs7 xs7VarC = xs7.c(this.c.build(), null);
        xs7VarC.a.r(this.b);
        return xs7VarC;
    }

    @Override // defpackage.ns7
    public void d(c73 c73Var) {
        this.c.setMandatorySystemGestureInsets(c73Var.d());
    }

    @Override // defpackage.ns7
    public void e(c73 c73Var) {
        this.c.setStableInsets(c73Var.d());
    }

    @Override // defpackage.ns7
    public void f(c73 c73Var) {
        this.c.setSystemGestureInsets(c73Var.d());
    }

    @Override // defpackage.ns7
    public void g(c73 c73Var) {
        this.c.setSystemWindowInsets(c73Var.d());
    }

    @Override // defpackage.ns7
    public void h(c73 c73Var) {
        this.c.setTappableElementInsets(c73Var.d());
    }

    public ks7() {
        this.c = new WindowInsets.Builder();
    }
}
