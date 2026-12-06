package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xo5 {
    public nk2 a;
    public int b;
    public final Set c;

    public xo5(nk2 nk2Var, int i, Set set) {
        this.a = nk2Var;
        this.b = i;
        this.c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xo5)) {
            return false;
        }
        xo5 xo5Var = (xo5) obj;
        return this.a.equals(xo5Var.a) && this.b == xo5Var.b && this.c.equals(xo5Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + g21.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "RankedCandidate(track=" + this.a + ", strongestWeight=" + this.b + ", sources=" + this.c + ")";
    }
}
