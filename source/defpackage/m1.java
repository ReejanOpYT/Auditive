package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class m1 implements Iterator {
    public final /* synthetic */ byte i = 0;
    public final Iterator m;
    public Object n;
    public final /* synthetic */ Object o;

    public m1(v1 v1Var) {
        this.o = v1Var;
        Collection collection = v1Var.m;
        this.n = collection;
        this.m = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        v1 v1Var = (v1) this.o;
        v1Var.b();
        if (v1Var.m == ((Collection) this.n)) {
            return;
        }
        ed0.i();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.m.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.i;
        Iterator it = this.m;
        switch (b) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.n = (Collection) entry.getValue();
                return ((n1) this.o).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.n = entry2;
                return entry2.getKey();
            default:
                a();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.i;
        Object obj = this.o;
        Iterator it = this.m;
        switch (b) {
            case 0:
                if (!(((Collection) this.n) != null)) {
                    ed0.l("no calls to next() since the last call to remove()");
                } else {
                    it.remove();
                    ((n1) obj).o.p -= ((Collection) this.n).size();
                    ((Collection) this.n).clear();
                    this.n = null;
                }
                break;
            case 1:
                Map.Entry entry = (Map.Entry) this.n;
                if (!(entry != null)) {
                    ed0.l("no calls to next() since the last call to remove()");
                } else {
                    Collection collection = (Collection) entry.getValue();
                    it.remove();
                    ((o1) obj).m.p -= collection.size();
                    collection.clear();
                    this.n = null;
                }
                break;
            default:
                it.remove();
                v1 v1Var = (v1) obj;
                v1Var.p.p--;
                v1Var.d();
                break;
        }
    }

    public m1(v1 v1Var, ListIterator listIterator) {
        this.o = v1Var;
        this.n = v1Var.m;
        this.m = listIterator;
    }

    public m1(o1 o1Var, Iterator it) {
        this.o = o1Var;
        this.m = it;
    }

    public m1(n1 n1Var) {
        this.o = n1Var;
        this.m = n1Var.n.entrySet().iterator();
    }
}
