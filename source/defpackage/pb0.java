package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pb0 implements Iterator {
    public final /* synthetic */ byte i = 2;
    public int m = 0;
    public final int n;
    public final /* synthetic */ Object o;

    public pb0(he8 he8Var) {
        this.o = he8Var;
        this.n = he8Var.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.i) {
            case 0:
                return this.m < this.n;
            case 1:
                return this.m < this.n;
            default:
                return this.m < this.n;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.i;
        Object obj = this.o;
        int i = this.n;
        switch (b) {
            case 0:
                int i2 = this.m;
                if (i2 < i) {
                    this.m = i2 + 1;
                    return Byte.valueOf(((ub0) obj).j(i2));
                }
                hs6.l();
                return null;
            case 1:
                int i3 = this.m;
                if (i3 < i) {
                    this.m = i3 + 1;
                    return Byte.valueOf(((wb0) obj).i(i3));
                }
                hs6.l();
                return null;
            default:
                int i4 = this.m;
                if (i4 < i) {
                    this.m = i4 + 1;
                    return Byte.valueOf(((he8) obj).b(i4));
                }
                hs6.l();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public pb0(ub0 ub0Var) {
        this.o = ub0Var;
        this.n = ub0Var.size();
    }

    public pb0(wb0 wb0Var) {
        this.o = wb0Var;
        this.n = wb0Var.size();
    }
}
