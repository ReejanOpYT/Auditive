package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class d83 implements Iterable, se3 {
    public final int i;
    public final int m;
    public final int n;

    public d83(int i, int i2, int i3) {
        if (i3 == 0) {
            ed0.j("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            ed0.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.i = i;
        this.m = ad1.q(i, i2, i3);
        this.n = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d83)) {
            return false;
        }
        if (isEmpty() && ((d83) obj).isEmpty()) {
            return true;
        }
        d83 d83Var = (d83) obj;
        return this.i == d83Var.i && this.m == d83Var.m && this.n == d83Var.n;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.i * 31) + this.m) * 31) + this.n;
    }

    public boolean isEmpty() {
        int i = this.m;
        int i2 = this.n;
        int i3 = this.i;
        if (i2 > 0) {
            return i3 > i;
        }
        return i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e83(this.i, this.m, this.n);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.m;
        int i2 = this.n;
        int i3 = this.i;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
