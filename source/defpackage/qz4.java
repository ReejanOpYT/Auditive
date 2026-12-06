package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qz4 extends rz4 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qz4(fs5 fs5Var, byte b) {
        super(fs5Var);
        this.d = b;
    }

    @Override // defpackage.rz4
    public final int d(View view) {
        int right;
        int i;
        switch (this.d) {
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

    @Override // defpackage.rz4
    public final int e(View view) {
        int iZ;
        int i;
        switch (this.d) {
            case 0:
                gs5 gs5Var = (gs5) view.getLayoutParams();
                iZ = fs5.z(view) + ((ViewGroup.MarginLayoutParams) gs5Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) gs5Var).rightMargin;
                break;
            default:
                gs5 gs5Var2 = (gs5) view.getLayoutParams();
                iZ = fs5.y(view) + ((ViewGroup.MarginLayoutParams) gs5Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) gs5Var2).bottomMargin;
                break;
        }
        return iZ + i;
    }

    @Override // defpackage.rz4
    public final int f(View view) {
        int iY;
        int i;
        switch (this.d) {
            case 0:
                gs5 gs5Var = (gs5) view.getLayoutParams();
                iY = fs5.y(view) + ((ViewGroup.MarginLayoutParams) gs5Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) gs5Var).bottomMargin;
                break;
            default:
                gs5 gs5Var2 = (gs5) view.getLayoutParams();
                iY = fs5.z(view) + ((ViewGroup.MarginLayoutParams) gs5Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) gs5Var2).rightMargin;
                break;
        }
        return iY + i;
    }

    @Override // defpackage.rz4
    public final int g(View view) {
        int left;
        int i;
        switch (this.d) {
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

    @Override // defpackage.rz4
    public final int h() {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((fs5) obj).m;
            default:
                return ((fs5) obj).n;
        }
    }

    @Override // defpackage.rz4
    public final int i() {
        int i;
        int iE;
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                fs5 fs5Var = (fs5) obj;
                i = fs5Var.m;
                iE = fs5Var.E();
                break;
            default:
                fs5 fs5Var2 = (fs5) obj;
                i = fs5Var2.n;
                iE = fs5Var2.C();
                break;
        }
        return i - iE;
    }

    @Override // defpackage.rz4
    public final int j() {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((fs5) obj).E();
            default:
                return ((fs5) obj).C();
        }
    }

    @Override // defpackage.rz4
    public final int k() {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((fs5) obj).k;
            default:
                return ((fs5) obj).l;
        }
    }

    @Override // defpackage.rz4
    public final int l() {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((fs5) obj).l;
            default:
                return ((fs5) obj).k;
        }
    }

    @Override // defpackage.rz4
    public final int m() {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((fs5) obj).D();
            default:
                return ((fs5) obj).F();
        }
    }

    @Override // defpackage.rz4
    public final int n() {
        int iD;
        int iE;
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                fs5 fs5Var = (fs5) obj;
                iD = fs5Var.m - fs5Var.D();
                iE = fs5Var.E();
                break;
            default:
                fs5 fs5Var2 = (fs5) obj;
                iD = fs5Var2.n - fs5Var2.F();
                iE = fs5Var2.C();
                break;
        }
        return iD - iE;
    }

    @Override // defpackage.rz4
    public final int o(View view) {
        byte b = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Rect rect = (Rect) obj;
                ((fs5) obj2).J(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) obj;
                ((fs5) obj2).J(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // defpackage.rz4
    public final int p(View view) {
        byte b = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Rect rect = (Rect) obj;
                ((fs5) obj2).J(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) obj;
                ((fs5) obj2).J(view, rect2);
                return rect2.top;
        }
    }

    @Override // defpackage.rz4
    public final void q(int i) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fs5) obj).N(i);
                break;
            default:
                ((fs5) obj).O(i);
                break;
        }
    }
}
