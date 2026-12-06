package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gh4 extends c2 implements Serializable {
    public final transient Map o;
    public transient int p;
    public transient fh4 q;

    public gh4(Map map) {
        if (map.isEmpty()) {
            this.o = map;
        } else {
            cr4.m();
            throw null;
        }
    }

    @Override // defpackage.c2
    public final Map a() {
        Map s1Var;
        Map map = this.n;
        if (map != null) {
            return map;
        }
        Map map2 = this.o;
        if (map2 instanceof NavigableMap) {
            s1Var = new p1(this, (NavigableMap) map2);
        } else {
            s1Var = map2 instanceof SortedMap ? new s1(this, (SortedMap) map2) : new n1(this, map2);
        }
        this.n = s1Var;
        return s1Var;
    }

    public final void b() {
        Map map = this.o;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.p = 0;
    }

    public final Collection c() {
        return (List) this.q.get();
    }
}
