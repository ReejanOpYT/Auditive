package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ds5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs5 b;

    public /* synthetic */ ds5(fs5 fs5Var, byte b) {
        this.a = b;
        this.b = fs5Var;
    }

    public final int a(View view) {
        int right;
        int i;
        switch (this.a) {
            case 0:
                gs5 gs5Var = (gs5) view.getLayoutParams();
                right = view.getRight() + ((gs5) view.getLayoutParams()).b.right;
                i = ((ViewGroup.MarginLayoutParams) gs5Var).rightMargin;
                break;
            default:
                gs5 gs5Var2 = (gs5) view.getLayoutParams();
                right = view.getBottom() + ((gs5) view.getLayoutParams()).b.bottom;
                i = ((ViewGroup.MarginLayoutParams) gs5Var2).bottomMargin;
                break;
        }
        return right + i;
    }

    public final int b(View view) {
        int left;
        int i;
        switch (this.a) {
            case 0:
                gs5 gs5Var = (gs5) view.getLayoutParams();
                left = view.getLeft() - ((gs5) view.getLayoutParams()).b.left;
                i = ((ViewGroup.MarginLayoutParams) gs5Var).leftMargin;
                break;
            default:
                gs5 gs5Var2 = (gs5) view.getLayoutParams();
                left = view.getTop() - ((gs5) view.getLayoutParams()).b.top;
                i = ((ViewGroup.MarginLayoutParams) gs5Var2).topMargin;
                break;
        }
        return left - i;
    }

    public final int c() {
        int i;
        int iE;
        byte b = this.a;
        fs5 fs5Var = this.b;
        switch (b) {
            case 0:
                i = fs5Var.m;
                iE = fs5Var.E();
                break;
            default:
                i = fs5Var.n;
                iE = fs5Var.C();
                break;
        }
        return i - iE;
    }

    public final int d() {
        byte b = this.a;
        fs5 fs5Var = this.b;
        switch (b) {
            case 0:
                return fs5Var.D();
            default:
                return fs5Var.F();
        }
    }
}
