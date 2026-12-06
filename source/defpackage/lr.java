package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lr implements Iterator, Map.Entry {
    public int i;
    public int m = -1;
    public boolean n;
    public final /* synthetic */ nr o;

    public lr(nr nrVar) {
        this.o = nrVar;
        this.i = nrVar.n - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.n) {
            ed0.l("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.m;
            nr nrVar = this.o;
            if (ua3.m(key, nrVar.e(i)) && ua3.m(entry.getValue(), nrVar.h(this.m))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.n) {
            return this.o.e(this.m);
        }
        ed0.l("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.n) {
            return this.o.h(this.m);
        }
        ed0.l("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m < this.i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.n) {
            ed0.l("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.m;
        nr nrVar = this.o;
        Object objE = nrVar.e(i);
        Object objH = nrVar.h(this.m);
        return (objE == null ? 0 : objE.hashCode()) ^ (objH != null ? objH.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            hs6.l();
            return null;
        }
        this.m++;
        this.n = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.n) {
            lo0.i();
            return;
        }
        this.o.f(this.m);
        this.m--;
        this.i--;
        this.n = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.n) {
            return this.o.g(this.m, obj);
        }
        ed0.l("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
