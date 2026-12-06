package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lu6 implements Iterator, se3 {
    public final SnapshotStateMap i;
    public final Iterator m;
    public int n;
    public Map.Entry o;
    public Map.Entry p;
    public final /* synthetic */ byte q;

    public lu6(SnapshotStateMap snapshotStateMap, Iterator it, byte b) {
        this.q = b;
        this.i = snapshotStateMap;
        this.m = it;
        this.n = snapshotStateMap.d().d;
        a();
    }

    public final void a() {
        this.o = this.p;
        Iterator it = this.m;
        this.p = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.p != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.q) {
            case 0:
                a();
                if (this.o != null) {
                    return new gg0(this);
                }
                lo0.i();
                return null;
            case 1:
                Map.Entry entry = this.p;
                if (entry != null) {
                    a();
                    return entry.getKey();
                }
                lo0.i();
                return null;
            default:
                Map.Entry entry2 = this.p;
                if (entry2 != null) {
                    a();
                    return entry2.getValue();
                }
                lo0.i();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        SnapshotStateMap snapshotStateMap = this.i;
        if (snapshotStateMap.d().d != this.n) {
            ed0.i();
            return;
        }
        Map.Entry entry = this.o;
        if (entry == null) {
            lo0.i();
            return;
        }
        snapshotStateMap.remove(entry.getKey());
        this.o = null;
        this.n = snapshotStateMap.d().d;
    }
}
