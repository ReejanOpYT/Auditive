package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m06 extends p06 implements Iterator {
    public n06 i;
    public n06 m;
    public final /* synthetic */ byte n;

    public m06(n06 n06Var, n06 n06Var2, byte b) {
        this.n = b;
        this.i = n06Var2;
        this.m = n06Var;
    }

    @Override // defpackage.p06
    public final void a(n06 n06Var) {
        n06 n06Var2;
        n06 n06Var3 = this.i;
        n06 n06VarB = null;
        if (n06Var3 == n06Var && n06Var == this.m) {
            this.m = null;
            this.i = null;
            n06Var3 = null;
        }
        n06 n06Var4 = n06Var3;
        if (n06Var3 == n06Var) {
            switch (this.n) {
                case 0:
                    n06Var2 = n06Var3.o;
                    break;
                default:
                    n06Var2 = n06Var3.n;
                    break;
            }
            n06Var4 = n06Var2;
            this.i = n06Var4;
        }
        n06 n06Var5 = this.m;
        if (n06Var5 == n06Var) {
            if (n06Var5 != n06Var4 && n06Var4 != null) {
                n06VarB = b(n06Var5);
            }
            this.m = n06VarB;
        }
    }

    public final n06 b(n06 n06Var) {
        switch (this.n) {
            case 0:
                return n06Var.n;
            default:
                return n06Var.o;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        n06 n06Var = this.m;
        n06 n06Var2 = this.i;
        this.m = (n06Var == n06Var2 || n06Var2 == null) ? null : b(n06Var);
        return n06Var;
    }
}
