package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ps7 extends os7 {
    public c73 n;

    public ps7(xs7 xs7Var, ps7 ps7Var) {
        super(xs7Var, ps7Var);
        this.n = null;
        this.n = ps7Var.n;
    }

    @Override // defpackage.us7
    public xs7 b() {
        return xs7.c(this.c.consumeStableInsets(), null);
    }

    @Override // defpackage.us7
    public xs7 c() {
        return xs7.c(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // defpackage.us7
    public final c73 j() {
        c73 c73Var = this.n;
        if (c73Var != null) {
            return c73Var;
        }
        WindowInsets windowInsets = this.c;
        c73 c73VarB = c73.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = c73VarB;
        return c73VarB;
    }

    @Override // defpackage.us7
    public boolean o() {
        return this.c.isConsumed();
    }

    public ps7(xs7 xs7Var, WindowInsets windowInsets) {
        super(xs7Var, windowInsets);
        this.n = null;
    }
}
