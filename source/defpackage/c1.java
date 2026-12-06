package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c1 implements Iterator, se3 {
    public byte i;
    public Object m;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.i;
        if (b == 0) {
            this.i = (byte) 3;
            a();
            return this.i == 1;
        }
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        ed0.j("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.i;
        if (b == 1) {
            this.i = (byte) 0;
            return this.m;
        }
        if (b != 2) {
            this.i = (byte) 3;
            a();
            if (this.i == 1) {
                this.i = (byte) 0;
                return this.m;
            }
        }
        hs6.l();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
