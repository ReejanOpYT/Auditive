package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jr implements Iterator, se3 {
    public int i;
    public int m;
    public boolean n;
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jr(nr nrVar, byte b) {
        this(nrVar.n);
        this.o = b;
        switch (b) {
            case 1:
                this.p = nrVar;
                this(nrVar.n);
                break;
            default:
                this.p = nrVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m < this.i;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objE;
        if (!hasNext()) {
            hs6.l();
            return null;
        }
        int i = this.m;
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case 0:
                objE = ((nr) obj).e(i);
                break;
            case 1:
                objE = ((nr) obj).h(i);
                break;
            default:
                objE = ((pr) obj).m[i];
                break;
        }
        this.m++;
        this.n = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.n) {
            ed0.l("Call next() before removing an element.");
            return;
        }
        int i = this.m - 1;
        this.m = i;
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case 0:
                ((nr) obj).f(i);
                break;
            case 1:
                ((nr) obj).f(i);
                break;
            default:
                ((pr) obj).a(i);
                break;
        }
        this.i--;
        this.n = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jr(pr prVar) {
        this(prVar.n);
        this.o = (byte) 2;
        this.p = prVar;
    }

    public jr(int i) {
        this.i = i;
    }
}
