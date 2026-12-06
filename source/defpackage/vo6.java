package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vo6 implements Iterator {
    public int i = -1;
    public boolean m;
    public Iterator n;
    public final /* synthetic */ ro6 o;

    public vo6(ro6 ro6Var) {
        this.o = ro6Var;
    }

    public final Iterator a() {
        Iterator it = this.n;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.o.n.entrySet().iterator();
        this.n = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.i + 1;
        ro6 ro6Var = this.o;
        return i < ro6Var.m.size() || (!ro6Var.n.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.m = true;
        int i = this.i + 1;
        this.i = i;
        ro6 ro6Var = this.o;
        return i < ro6Var.m.size() ? (Map.Entry) ro6Var.m.get(this.i) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.m) {
            ed0.l("remove() was called before next()");
            return;
        }
        this.m = false;
        int i = ro6.r;
        ro6 ro6Var = this.o;
        ro6Var.b();
        if (this.i >= ro6Var.m.size()) {
            a().remove();
            return;
        }
        int i2 = this.i;
        this.i = i2 - 1;
        ro6Var.g(i2);
    }
}
