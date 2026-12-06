package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h62 implements Iterator, se3 {
    public final Iterator m;
    public Object o;
    public final /* synthetic */ fa6 p;
    public final /* synthetic */ byte i = 0;
    public int n = -1;

    public h62(i62 i62Var) {
        this.p = i62Var;
        this.m = i62Var.a.iterator();
    }

    public void a() {
        Object next;
        i62 i62Var = (i62) this.p;
        do {
            Iterator it = this.m;
            if (!it.hasNext()) {
                this.n = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) i62Var.c.invoke(next)).booleanValue() != i62Var.b);
        this.o = next;
        this.n = 1;
    }

    public void b() {
        Iterator it = this.m;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((w17) this.p).c.invoke(next)).booleanValue()) {
                this.n = 1;
                this.o = next;
                return;
            }
        }
        this.n = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.i) {
            case 0:
                if (this.n == -1) {
                    a();
                }
                return this.n == 1;
            default:
                if (this.n == -1) {
                    b();
                }
                return this.n == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.i) {
            case 0:
                if (this.n == -1) {
                    a();
                }
                if (this.n == 0) {
                    hs6.l();
                    return null;
                }
                Object obj = this.o;
                this.o = null;
                this.n = -1;
                return obj;
            default:
                if (this.n == -1) {
                    b();
                }
                if (this.n == 0) {
                    hs6.l();
                    return null;
                }
                Object obj2 = this.o;
                this.o = null;
                this.n = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h62(w17 w17Var) {
        this.p = w17Var;
        this.m = w17Var.b.iterator();
    }
}
