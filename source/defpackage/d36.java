package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d36 {
    public final nk2 a;
    public final int b;
    public final Set c;
    public final boolean d;
    public final boolean e;
    public final double f;

    public d36(nk2 nk2Var, int i, Set set, boolean z, boolean z2, double d) {
        this.a = nk2Var;
        this.b = i;
        this.c = set;
        this.d = z;
        this.e = z2;
        this.f = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d36)) {
            return false;
        }
        d36 d36Var = (d36) obj;
        return this.a.equals(d36Var.a) && this.b == d36Var.b && this.c.equals(d36Var.c) && this.d == d36Var.d && this.e == d36Var.e && Double.compare(this.f, d36Var.f) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f) + gn4.e(gn4.e((this.c.hashCode() + g21.c(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "Scored(track=" + this.a + ", weight=" + this.b + ", tags=" + this.c + ", fresh=" + this.d + ", familiar=" + this.e + ", score=" + this.f + ")";
    }
}
