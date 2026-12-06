package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l23 extends i1 {
    public final g2 i;
    public final int m;
    public final int n;

    public l23(g2 g2Var, int i, int i2) {
        this.i = g2Var;
        this.m = i;
        be1.M(i, i2, g2Var.a());
        this.n = i2 - i;
    }

    @Override // defpackage.c0
    public final int a() {
        return this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        be1.I(i, this.n);
        return this.i.get(this.m + i);
    }

    @Override // defpackage.i1, java.util.List
    public final List subList(int i, int i2) {
        be1.M(i, i2, this.n);
        int i3 = this.m;
        return new l23(this.i, i + i3, i3 + i2);
    }
}
