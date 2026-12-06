package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lp0 implements Iterator {
    public int i;
    public int m;
    public int n;
    public final /* synthetic */ op0 o;
    public final /* synthetic */ byte p;
    public final /* synthetic */ op0 q;

    public lp0(op0 op0Var, byte b) {
        this.p = b;
        this.q = op0Var;
        this.o = op0Var;
        this.i = op0Var.p;
        this.m = op0Var.isEmpty() ? -1 : 0;
        this.n = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object np0Var;
        op0 op0Var = this.o;
        if (op0Var.p != this.i) {
            ed0.i();
            return null;
        }
        if (!hasNext()) {
            hs6.l();
            return null;
        }
        int i = this.m;
        this.n = i;
        byte b = this.p;
        op0 op0Var2 = this.q;
        switch (b) {
            case 0:
                np0Var = op0Var2.i()[i];
                break;
            case 1:
                np0Var = new np0(op0Var2, i);
                break;
            default:
                np0Var = op0Var2.j()[i];
                break;
        }
        int i2 = this.m + 1;
        if (i2 >= op0Var.q) {
            i2 = -1;
        }
        this.m = i2;
        return np0Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        op0 op0Var = this.o;
        int i = op0Var.p;
        int i2 = this.i;
        if (i != i2) {
            ed0.i();
            return;
        }
        int i3 = this.n;
        if (!(i3 >= 0)) {
            ed0.l("no calls to next() since the last call to remove()");
            return;
        }
        this.i = i2 + 32;
        Object obj = op0.u;
        op0Var.remove(op0Var.i()[i3]);
        this.m--;
        this.n = -1;
    }
}
