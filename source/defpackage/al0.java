package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class al0 {
    public int a;
    public int b;
    public int[] c;
    public int d;

    public al0() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.d = iHighestOneBit - 1;
        this.c = new int[iHighestOneBit];
    }

    public void a(int i) {
        int[] iArr = this.c;
        int i2 = this.b;
        iArr[i2] = i;
        int i3 = this.d & (i2 + 1);
        this.b = i3;
        int i4 = this.a;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 < 0) {
                cr4.h("Max array capacity exceeded");
                return;
            }
            int[] iArr2 = new int[i6];
            qr.L(0, i4, length, iArr, iArr2);
            qr.L(i5, 0, this.a, this.c, iArr2);
            this.c = iArr2;
            this.a = 0;
            this.b = length;
            this.d = i6 - 1;
        }
    }

    public void b(int i, int i2) {
        if (i < 0) {
            ed0.j("Layout positions must be non-negative");
            return;
        }
        if (i2 < 0) {
            ed0.j("Pixel distance must be non-negative");
            return;
        }
        int i3 = this.d;
        int i4 = i3 * 2;
        int[] iArr = this.c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 * 4];
            this.c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.c;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.d++;
    }

    public void c(RecyclerView recyclerView, boolean z) {
        this.d = 0;
        int[] iArr = this.c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        fs5 fs5Var = recyclerView.w;
        if (recyclerView.v == null || fs5Var == null || !fs5Var.h) {
            return;
        }
        if (z) {
            if (!recyclerView.o.z()) {
                fs5Var.h(recyclerView.v.a(), this);
            }
        } else if (!recyclerView.G()) {
            fs5Var.g(this.a, this.b, recyclerView.m0, this);
        }
        int i = this.d;
        if (i > fs5Var.i) {
            fs5Var.i = i;
            fs5Var.j = z;
            recyclerView.m.k();
        }
    }
}
