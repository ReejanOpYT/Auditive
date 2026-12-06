package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v02 extends is5 {
    public final /* synthetic */ x02 a;

    public v02(x02 x02Var) {
        this.a = x02Var;
    }

    @Override // defpackage.is5
    public final void a(RecyclerView recyclerView) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        x02 x02Var = this.a;
        int i = x02Var.a;
        int iComputeVerticalScrollRange = x02Var.s.computeVerticalScrollRange();
        int i2 = x02Var.r;
        x02Var.t = iComputeVerticalScrollRange - i2 > 0 && i2 >= i;
        int iComputeHorizontalScrollRange = x02Var.s.computeHorizontalScrollRange();
        int i3 = x02Var.q;
        boolean z = iComputeHorizontalScrollRange - i3 > 0 && i3 >= i;
        x02Var.u = z;
        boolean z2 = x02Var.t;
        if (!z2 && !z) {
            if (x02Var.v != 0) {
                x02Var.d(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i2;
            x02Var.l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
            x02Var.k = Math.min(i2, (i2 * i2) / iComputeVerticalScrollRange);
        }
        if (x02Var.u) {
            float f2 = iComputeHorizontalScrollOffset;
            float f3 = i3;
            x02Var.o = (int) ((((f3 / 2.0f) + f2) * f3) / iComputeHorizontalScrollRange);
            x02Var.n = Math.min(i3, (i3 * i3) / iComputeHorizontalScrollRange);
        }
        byte b = x02Var.v;
        if (b == 0 || b == 1) {
            x02Var.d(1);
        }
    }
}
