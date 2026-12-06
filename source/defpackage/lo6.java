package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lo6 implements qt0, Iterable, se3 {
    public final ko6 i;
    public final int m;
    public final int n;

    public lo6(ko6 ko6Var, int i, int i2) {
        this.i = ko6Var;
        this.m = i;
        this.n = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lo6)) {
            return false;
        }
        lo6 lo6Var = (lo6) obj;
        return lo6Var.m == this.m && lo6Var.n == this.n && lo6Var.i == this.i;
    }

    public final int hashCode() {
        return (this.i.hashCode() * 31) + this.m;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ko6 ko6Var = this.i;
        if (ko6Var.s != this.n) {
            mo6.e();
        }
        int i = this.m;
        ko6Var.i(i);
        return new do2(ko6Var, i + 1, ko6Var.i[(i * 5) + 3] + i);
    }
}
