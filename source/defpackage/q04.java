package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q04 implements Iterator {
    public final /* synthetic */ byte i = 1;
    public Iterator m;

    public q04(Iterator it) {
        it.getClass();
        this.m = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.i) {
            case 0:
                break;
        }
        return this.m.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.i) {
            case 0:
                return ((Map.Entry) this.m.next()).getValue();
            default:
                return (String) this.m.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.i) {
            case 0:
                this.m.remove();
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public /* synthetic */ q04() {
    }
}
