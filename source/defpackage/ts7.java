package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ts7 extends ss7 {
    public static final xs7 s = xs7.c(WindowInsets.CONSUMED, null);

    public ts7(xs7 xs7Var, WindowInsets windowInsets) {
        super(xs7Var, windowInsets);
    }

    @Override // defpackage.ss7, defpackage.os7, defpackage.us7
    public c73 g(int i) {
        return c73.c(this.c.getInsets(ws7.a(i)));
    }

    @Override // defpackage.ss7, defpackage.os7, defpackage.us7
    public c73 h(int i) {
        return c73.c(this.c.getInsetsIgnoringVisibility(ws7.a(i)));
    }

    @Override // defpackage.ss7, defpackage.os7, defpackage.us7
    public boolean q(int i) {
        return this.c.isVisible(ws7.a(i));
    }

    public ts7(xs7 xs7Var, ts7 ts7Var) {
        super(xs7Var, ts7Var);
    }
}
