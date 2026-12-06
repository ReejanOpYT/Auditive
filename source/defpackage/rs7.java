package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class rs7 extends qs7 {
    public c73 o;
    public c73 p;
    public c73 q;

    public rs7(xs7 xs7Var, WindowInsets windowInsets) {
        super(xs7Var, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // defpackage.us7
    public c73 i() {
        c73 c73Var = this.p;
        if (c73Var != null) {
            return c73Var;
        }
        c73 c73VarC = c73.c(this.c.getMandatorySystemGestureInsets());
        this.p = c73VarC;
        return c73VarC;
    }

    @Override // defpackage.us7
    public c73 k() {
        c73 c73Var = this.o;
        if (c73Var != null) {
            return c73Var;
        }
        c73 c73VarC = c73.c(this.c.getSystemGestureInsets());
        this.o = c73VarC;
        return c73VarC;
    }

    @Override // defpackage.us7
    public c73 m() {
        c73 c73Var = this.q;
        if (c73Var != null) {
            return c73Var;
        }
        c73 c73VarC = c73.c(this.c.getTappableElementInsets());
        this.q = c73VarC;
        return c73VarC;
    }

    @Override // defpackage.os7, defpackage.us7
    public xs7 n(int i, int i2, int i3, int i4) {
        return xs7.c(this.c.inset(i, i2, i3, i4), null);
    }

    public rs7(xs7 xs7Var, rs7 rs7Var) {
        super(xs7Var, rs7Var);
        this.o = null;
        this.p = null;
        this.q = null;
    }
}
