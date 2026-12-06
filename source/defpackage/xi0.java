package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xi0 implements Iterator, se3 {
    public final int i;
    public boolean m;
    public int n;

    public xi0(char c, char c2) {
        this.i = c2;
        boolean z = c <= c2;
        this.m = z;
        this.n = z ? c : c2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.n;
        if (i != this.i) {
            this.n = i + 1;
        } else {
            if (!this.m) {
                hs6.l();
                return null;
            }
            this.m = false;
        }
        return Character.valueOf((char) i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
