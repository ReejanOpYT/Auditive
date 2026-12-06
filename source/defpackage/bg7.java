package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bg7 implements Iterator, se3 {
    public Object[] i = ag7.e.d;
    public int m;
    public int n;

    public final void a(Object[] objArr, int i, int i2) {
        this.i = objArr;
        this.m = i;
        this.n = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.n < this.m;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
