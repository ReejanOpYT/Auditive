package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ss7 extends rs7 {
    public static final xs7 r = xs7.c(WindowInsets.CONSUMED, null);

    public ss7(xs7 xs7Var, WindowInsets windowInsets) {
        super(xs7Var, windowInsets);
    }

    @Override // defpackage.os7, defpackage.us7
    public final void d(View view) {
    }

    @Override // defpackage.os7, defpackage.us7
    public c73 g(int i) {
        return c73.c(this.c.getInsets(vs7.a(i)));
    }

    @Override // defpackage.os7, defpackage.us7
    public c73 h(int i) {
        return c73.c(this.c.getInsetsIgnoringVisibility(vs7.a(i)));
    }

    @Override // defpackage.os7, defpackage.us7
    public boolean q(int i) {
        return this.c.isVisible(vs7.a(i));
    }

    public ss7(xs7 xs7Var, ss7 ss7Var) {
        super(xs7Var, ss7Var);
    }
}
