package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mq1 implements Iterator, se3 {
    public final /* synthetic */ byte i = 1;
    public final Iterator m;
    public int n;

    public mq1(nq1 nq1Var, byte b) {
        this.n = nq1Var.c;
        this.m = nq1Var.b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.i;
        Iterator it = this.m;
        switch (b) {
            case 0:
                break;
            case 1:
                return it.hasNext();
            default:
                return this.n > 0 && it.hasNext();
        }
        while (this.n > 0 && it.hasNext()) {
            it.next();
            this.n--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.i;
        Iterator it = this.m;
        switch (b) {
            case 0:
                break;
            case 1:
                int i = this.n;
                this.n = i + 1;
                if (i >= 0) {
                    return new z23(i, it.next());
                }
                o90.O();
                throw null;
            default:
                int i2 = this.n;
                if (i2 != 0) {
                    this.n = i2 - 1;
                    return it.next();
                }
                hs6.l();
                return null;
        }
        while (this.n > 0 && it.hasNext()) {
            it.next();
            this.n--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public mq1(Iterator it) {
        it.getClass();
        this.m = it;
    }

    public mq1(nq1 nq1Var) {
        this.m = nq1Var.b.iterator();
        this.n = nq1Var.c;
    }
}
