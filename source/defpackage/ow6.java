package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ow6 implements fa6, oq1 {
    public final fa6 a;
    public final int b;
    public final int c;

    public ow6(fa6 fa6Var, int i, int i2) {
        fa6Var.getClass();
        this.a = fa6Var;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            ed0.d(gn4.l(i, "startIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 < 0) {
            ed0.d(gn4.l(i2, "endIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        ed0.d(oj5.k("endIndex should be not less than startIndex, but was ", i2, " < ", i));
        throw null;
    }

    @Override // defpackage.oq1
    public final fa6 a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? this : new ow6(this.a, i3, i + i3);
    }

    @Override // defpackage.oq1
    public final fa6 b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? vt1.a : new ow6(this.a, i3 + i, i2);
    }

    @Override // defpackage.fa6
    public final Iterator iterator() {
        return new uk2(this);
    }
}
