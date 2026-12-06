package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g2 extends i1 {
    public abstract g2 b(int i, Object obj);

    @Override // defpackage.c0, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.c0, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract g2 d(Object obj);

    public g2 f(Collection collection) {
        k65 k65VarG = g();
        k65VarG.addAll(collection);
        return k65VarG.d();
    }

    public abstract k65 g();

    public abstract g2 i(f2 f2Var);

    @Override // defpackage.i1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract g2 j(int i);

    public abstract g2 k(int i, Object obj);

    @Override // defpackage.i1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.i1, java.util.List
    public final List subList(int i, int i2) {
        return new l23(this, i, i2);
    }
}
