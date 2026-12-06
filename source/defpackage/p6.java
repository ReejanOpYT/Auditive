package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class p6 implements rg2, Serializable {
    public final Object i;
    public final Class m;
    public final String n;
    public final String o;
    public final boolean p = false;
    public final byte q;
    public final int r;

    /* JADX WARN: Multi-variable type inference failed */
    public p6(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.i = obj;
        this.m = cls;
        this.n = str;
        this.o = str2;
        this.q = i;
        this.r = i2 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p6)) {
            return false;
        }
        p6 p6Var = (p6) obj;
        return this.p == p6Var.p && this.q == p6Var.q && this.r == p6Var.r && ua3.m(this.i, p6Var.i) && this.m.equals(p6Var.m) && this.n.equals(p6Var.n) && this.o.equals(p6Var.o);
    }

    @Override // defpackage.rg2
    public final int getArity() {
        return this.q;
    }

    public final int hashCode() {
        Object obj = this.i;
        return ((((gn4.d(gn4.d((this.m.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, 31, this.n), 31, this.o) + (this.p ? 1231 : 1237)) * 31) + this.q) * 31) + this.r;
    }

    public final String toString() {
        dt5.a.getClass();
        return et5.a(this);
    }
}
