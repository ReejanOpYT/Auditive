package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class t1 extends o1 implements SortedSet {
    public final /* synthetic */ gh4 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(gh4 gh4Var, SortedMap sortedMap) {
        super(gh4Var, sortedMap);
        this.n = gh4Var;
    }

    public SortedMap a() {
        return (SortedMap) this.i;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new t1(this.n, a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new t1(this.n, a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new t1(this.n, a().tailMap(obj));
    }
}
