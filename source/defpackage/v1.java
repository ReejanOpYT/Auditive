package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class v1 extends AbstractCollection implements List {
    public final Object i;
    public Collection m;
    public final v1 n;
    public final Collection o;
    public final /* synthetic */ gh4 p;
    public final /* synthetic */ gh4 q;

    public v1(gh4 gh4Var, Object obj, List list, v1 v1Var) {
        this.q = gh4Var;
        this.p = gh4Var;
        this.i = obj;
        this.m = list;
        this.n = v1Var;
        this.o = v1Var == null ? null : v1Var.m;
    }

    public final void a() {
        v1 v1Var = this.n;
        if (v1Var != null) {
            v1Var.a();
        } else {
            this.p.o.put(this.i, this.m);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.m.isEmpty();
        boolean zAdd = this.m.add(obj);
        if (zAdd) {
            this.p.p++;
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.m).addAll(i, collection);
        if (zAddAll) {
            this.q.p += this.m.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    public final void b() {
        Collection collection;
        v1 v1Var = this.n;
        if (v1Var != null) {
            v1Var.b();
            if (v1Var.m == this.o) {
                return;
            }
            ed0.i();
            return;
        }
        if (!this.m.isEmpty() || (collection = (Collection) this.p.o.get(this.i)) == null) {
            return;
        }
        this.m = collection;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.m.clear();
        this.p.p -= size;
        d();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        b();
        return this.m.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        b();
        return this.m.containsAll(collection);
    }

    public final void d() {
        v1 v1Var = this.n;
        if (v1Var != null) {
            v1Var.d();
        } else if (this.m.isEmpty()) {
            this.p.o.remove(this.i);
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.m.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        b();
        return ((List) this.m).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        b();
        return this.m.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.m).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        b();
        return new m1(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.m).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new u1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.m.remove(obj);
        if (zRemove) {
            this.p.p--;
            d();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.m.removeAll(collection);
        if (zRemoveAll) {
            this.p.p += this.m.size() - size;
            d();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.m.retainAll(collection);
        if (zRetainAll) {
            this.p.p += this.m.size() - size;
            d();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        b();
        return ((List) this.m).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        b();
        return this.m.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        b();
        List listSubList = ((List) this.m).subList(i, i2);
        v1 v1Var = this.n;
        if (v1Var == null) {
            v1Var = this;
        }
        boolean z = listSubList instanceof RandomAccess;
        gh4 gh4Var = this.q;
        Object obj = this.i;
        return z ? new r1(gh4Var, obj, listSubList, v1Var) : new v1(gh4Var, obj, listSubList, v1Var);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.m.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        b();
        return new u1(this, i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        b();
        Object objRemove = ((List) this.m).remove(i);
        this.q.p--;
        d();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        b();
        boolean zIsEmpty = this.m.isEmpty();
        ((List) this.m).add(i, obj);
        this.q.p++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.m.addAll(collection);
        if (zAddAll) {
            this.p.p += this.m.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }
}
