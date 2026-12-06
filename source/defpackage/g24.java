package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g24 {
    public final int a;
    public final List b;
    public final long c;
    public final Object d;
    public final t40 e;
    public final th3 f;
    public final boolean g = false;
    public final int h;
    public final int[] i;
    public int j;
    public int k;

    public g24(int i, int i2, List list, long j, Object obj, t40 t40Var, th3 th3Var) {
        this.a = i;
        this.b = list;
        this.c = j;
        this.d = obj;
        this.e = t40Var;
        this.f = th3Var;
        int size = list.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            a75 a75Var = (a75) list.get(i3);
            iMax = Math.max(iMax, !this.g ? a75Var.m : a75Var.i);
        }
        this.h = iMax;
        this.i = new int[this.b.size() * 2];
        this.k = Integer.MIN_VALUE;
    }

    public final void a(int i) {
        this.j += i;
        int[] iArr = this.i;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            boolean z = this.g;
            if ((z && i2 % 2 == 1) || (!z && i2 % 2 == 0)) {
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    public final void b(int i, int i2, int i3) {
        int i4;
        this.j = i;
        boolean z = this.g;
        this.k = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            a75 a75Var = (a75) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.i;
            if (z) {
                iArr[i6] = Math.round((1.0f + (this.f != th3.i ? 0.0f * (-1.0f) : 0.0f)) * ((i2 - a75Var.i) / 2.0f));
                iArr[i6 + 1] = i;
                i4 = a75Var.m;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                t40 t40Var = this.e;
                if (t40Var == null) {
                    throw g21.e("null verticalAlignment");
                }
                iArr[i7] = t40Var.a(a75Var.m, i3);
                i4 = a75Var.i;
            }
            i += i4;
        }
    }
}
