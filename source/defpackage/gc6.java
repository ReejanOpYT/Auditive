package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gc6 extends fc6 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.i).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.i.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (this.m.apply(next)) {
                return next;
            }
        }
        hs6.l();
        return null;
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new gc6(((SortedSet) this.i).headSet(obj), this.m);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.i;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.m.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new gc6(((SortedSet) this.i).subSet(obj, obj2), this.m);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new gc6(((SortedSet) this.i).tailSet(obj), this.m);
    }
}
