package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e65 implements Iterator, se3 {
    public final /* synthetic */ byte i = 0;
    public final Iterator m;

    public e65(b65 b65Var) {
        bg7[] bg7VarArr = new bg7[8];
        for (int i = 0; i < 8; i++) {
            bg7VarArr[i] = new dg7(this);
        }
        this.m = new c65(b65Var, bg7VarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.i) {
            case 0:
                return ((c65) this.m).n;
            default:
                return this.m.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.i) {
            case 0:
                return (Map.Entry) ((c65) this.m).next();
            default:
                return (um7) this.m.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.i) {
            case 0:
                ((c65) this.m).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e65(sm7 sm7Var) {
        this.m = sm7Var.u.iterator();
    }
}
