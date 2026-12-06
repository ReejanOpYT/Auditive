package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o06 extends p06 implements Iterator {
    public n06 i;
    public boolean m = true;
    public final /* synthetic */ q06 n;

    public o06(q06 q06Var) {
        this.n = q06Var;
    }

    @Override // defpackage.p06
    public final void a(n06 n06Var) {
        n06 n06Var2 = this.i;
        if (n06Var == n06Var2) {
            n06 n06Var3 = n06Var2.o;
            this.i = n06Var3;
            this.m = n06Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.m) {
            return this.n.i != null;
        }
        n06 n06Var = this.i;
        return (n06Var == null || n06Var.n == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.m) {
            this.m = false;
            n06 n06Var = this.n.i;
            this.i = n06Var;
            return n06Var;
        }
        n06 n06Var2 = this.i;
        n06 n06Var3 = n06Var2 != null ? n06Var2.n : null;
        this.i = n06Var3;
        return n06Var3;
    }
}
