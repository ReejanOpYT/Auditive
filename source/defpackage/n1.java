package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class n1 extends AbstractMap {
    public transient l1 i;
    public transient b2 m;
    public final transient Map n;
    public final /* synthetic */ gh4 o;

    public n1(gh4 gh4Var, Map map) {
        this.o = gh4Var;
        this.n = map;
    }

    public final h23 a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z = list instanceof RandomAccess;
        gh4 gh4Var = this.o;
        return new h23(key, z ? new r1(gh4Var, key, list, null) : new v1(gh4Var, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        gh4 gh4Var = this.o;
        if (this.n == gh4Var.o) {
            gh4Var.b();
            return;
        }
        m1 m1Var = new m1(this);
        while (m1Var.hasNext()) {
            m1Var.next();
            m1Var.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.n;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        l1 l1Var = this.i;
        if (l1Var != null) {
            return l1Var;
        }
        l1 l1Var2 = new l1(this);
        this.i = l1Var2;
        return l1Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.n.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.n;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z = list instanceof RandomAccess;
        gh4 gh4Var = this.o;
        return z ? new r1(gh4Var, obj, list, null) : new v1(gh4Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.n.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set t1Var;
        gh4 gh4Var = this.o;
        Set set = gh4Var.i;
        if (set != null) {
            return set;
        }
        Map map = gh4Var.o;
        if (map instanceof NavigableMap) {
            t1Var = new q1(gh4Var, (NavigableMap) map);
        } else {
            t1Var = map instanceof SortedMap ? new t1(gh4Var, (SortedMap) map) : new o1(gh4Var, map);
        }
        gh4Var.i = t1Var;
        return t1Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.n.remove(obj);
        if (collection == null) {
            return null;
        }
        gh4 gh4Var = this.o;
        Collection collectionC = gh4Var.c();
        collectionC.addAll(collection);
        gh4Var.p -= collection.size();
        collection.clear();
        return collectionC;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.n.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.n.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        b2 b2Var = this.m;
        if (b2Var != null) {
            return b2Var;
        }
        b2 b2Var2 = new b2(this);
        this.m = b2Var2;
        return b2Var2;
    }
}
