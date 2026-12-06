package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d72 implements Iterator, se3 {
    public final Iterator i;
    public Iterator m;
    public byte n;
    public final /* synthetic */ nh1 o;

    public d72(nh1 nh1Var) {
        this.o = nh1Var;
        this.i = new h62((i62) nh1Var.b);
    }

    public final boolean a() {
        Iterator it;
        Iterator it2 = this.m;
        if (it2 != null && it2.hasNext()) {
            this.n = (byte) 1;
            return true;
        }
        do {
            Iterator it3 = this.i;
            if (!it3.hasNext()) {
                this.n = (byte) 2;
                this.m = null;
                return false;
            }
            it = (Iterator) ma6.i.invoke(((vg0) this.o.c).invoke(it3.next()));
        } while (!it.hasNext());
        this.m = it;
        this.n = (byte) 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.n;
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        return a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.n;
        if (b == 2) {
            hs6.l();
            return null;
        }
        if (b == 0 && !a()) {
            hs6.l();
            return null;
        }
        this.n = (byte) 0;
        Iterator it = this.m;
        it.getClass();
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
