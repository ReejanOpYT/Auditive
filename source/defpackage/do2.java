package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class do2 implements Iterator, se3 {
    public final ko6 i;
    public final int m;
    public int n;
    public final int o;

    public do2(ko6 ko6Var, int i, int i2) {
        this.i = ko6Var;
        this.m = i2;
        this.n = i;
        this.o = ko6Var.s;
        if (ko6Var.r) {
            mo6.e();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.n < this.m;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ko6 ko6Var = this.i;
        int i = ko6Var.s;
        int i2 = this.o;
        if (i != i2) {
            mo6.e();
        }
        int i3 = this.n;
        this.n = ko6Var.i[(i3 * 5) + 3] + i3;
        return new lo6(ko6Var, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
