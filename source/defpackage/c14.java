package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class c14 {
    public final mc6 a;
    public final int b;
    public final List c;
    public final List d;

    public c14(mc6 mc6Var, int i, List list, List list2) {
        this.a = mc6Var;
        this.b = i;
        this.c = list;
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c14)) {
            return false;
        }
        c14 c14Var = (c14) obj;
        return this.a.equals(c14Var.a) && this.b == c14Var.b && this.c.equals(c14Var.c) && this.d.equals(c14Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + gn4.f(g21.c(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        return "MatchResult(entry=" + this.a + ", score=" + this.b + ", titleMatchedRanges=" + this.c + ", subtitleMatchedRanges=" + this.d + ")";
    }
}
