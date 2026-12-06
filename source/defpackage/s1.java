package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class s1 extends n1 implements SortedMap {
    public SortedSet p;
    public final /* synthetic */ gh4 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(gh4 gh4Var, SortedMap sortedMap) {
        super(gh4Var, sortedMap);
        this.q = gh4Var;
    }

    public SortedSet b() {
        return new t1(this.q, d());
    }

    @Override // defpackage.n1, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.p;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.p = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.n;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new s1(this.q, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new s1(this.q, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new s1(this.q, d().tailMap(obj));
    }
}
