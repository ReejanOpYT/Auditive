package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eo3 {
    public rz4 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public eo3() {
        c();
    }

    public final void a() {
        boolean z = this.d;
        rz4 rz4Var = this.a;
        this.c = z ? rz4Var.i() : rz4Var.m();
    }

    public final void b(View view, int i) {
        rz4 rz4Var = this.a;
        int iN = Integer.MIN_VALUE == rz4Var.a ? 0 : rz4Var.n() - rz4Var.a;
        if (iN >= 0) {
            boolean z = this.d;
            rz4 rz4Var2 = this.a;
            if (z) {
                int iD = rz4Var2.d(view);
                rz4 rz4Var3 = this.a;
                this.c = (Integer.MIN_VALUE != rz4Var3.a ? rz4Var3.n() - rz4Var3.a : 0) + iD;
            } else {
                this.c = rz4Var2.g(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        rz4 rz4Var4 = this.a;
        if (!z2) {
            int iG = rz4Var4.g(view);
            int iM = iG - this.a.m();
            this.c = iG;
            if (iM > 0) {
                int i2 = (this.a.i() - Math.min(0, (this.a.i() - iN) - this.a.d(view))) - (this.a.e(view) + iG);
                if (i2 < 0) {
                    this.c -= Math.min(iM, -i2);
                    return;
                }
                return;
            }
            return;
        }
        int i3 = (rz4Var4.i() - iN) - this.a.d(view);
        this.c = this.a.i() - i3;
        if (i3 > 0) {
            int iE = this.c - this.a.e(view);
            int iM2 = this.a.m();
            int iMin = iE - (Math.min(this.a.g(view) - iM2, 0) + iM2);
            if (iMin < 0) {
                this.c = Math.min(i3, -iMin) + this.c;
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
    }
}
