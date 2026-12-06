package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements Iterator {
    public final Iterator i;
    public Object m = null;
    public Collection n = null;
    public Iterator o = ub3.i;
    public final /* synthetic */ gh4 p;

    public k1(gh4 gh4Var) {
        this.p = gh4Var;
        this.i = gh4Var.o.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i.hasNext() || this.o.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.o.hasNext()) {
            Map.Entry entry = (Map.Entry) this.i.next();
            this.m = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.n = collection;
            this.o = collection.iterator();
        }
        return this.o.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.o.remove();
        Collection collection = this.n;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.i.remove();
        }
        this.p.p--;
    }
}
