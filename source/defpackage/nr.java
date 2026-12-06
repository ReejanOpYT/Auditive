package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nr extends bm6 implements Map {
    public ir o;
    public kr p;
    public mr q;

    @Override // java.util.Map
    public final Set entrySet() {
        ir irVar = this.o;
        if (irVar != null) {
            return irVar;
        }
        ir irVar2 = new ir(this, (byte) 0);
        this.o = irVar2;
        return irVar2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i = this.n;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.n;
    }

    @Override // java.util.Map
    public final Set keySet() {
        kr krVar = this.p;
        if (krVar != null) {
            return krVar;
        }
        kr krVar2 = new kr(this);
        this.p = krVar2;
        return krVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.n;
        int i = this.n;
        int[] iArr = this.i;
        if (iArr.length < size) {
            this.i = Arrays.copyOf(iArr, size);
            this.m = Arrays.copyOf(this.m, size * 2);
        }
        if (this.n != i) {
            ed0.i();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        mr mrVar = this.q;
        if (mrVar != null) {
            return mrVar;
        }
        mr mrVar2 = new mr(this);
        this.q = mrVar2;
        return mrVar2;
    }
}
