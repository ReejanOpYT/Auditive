package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class qs7 extends ps7 {
    public qs7(xs7 xs7Var, WindowInsets windowInsets) {
        super(xs7Var, windowInsets);
    }

    @Override // defpackage.us7
    public xs7 a() {
        return xs7.c(this.c.consumeDisplayCutout(), null);
    }

    @Override // defpackage.os7, defpackage.us7
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qs7)) {
            return false;
        }
        qs7 qs7Var = (qs7) obj;
        return Objects.equals(this.c, qs7Var.c) && Objects.equals(this.g, qs7Var.g) && os7.B(this.h, qs7Var.h);
    }

    @Override // defpackage.us7
    public xg1 f() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new xg1(displayCutout);
    }

    @Override // defpackage.us7
    public int hashCode() {
        return this.c.hashCode();
    }

    public qs7(xs7 xs7Var, qs7 qs7Var) {
        super(xs7Var, qs7Var);
    }
}
