package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qe0 {
    public final nk2 a;
    public int b;
    public final Set c;
    public final boolean d;

    public qe0(nk2 nk2Var, int i, Set set, boolean z) {
        this.a = nk2Var;
        this.b = i;
        this.c = set;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qe0)) {
            return false;
        }
        qe0 qe0Var = (qe0) obj;
        return this.a.equals(qe0Var.a) && this.b == qe0Var.b && this.c.equals(qe0Var.c) && this.d == qe0Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + g21.c(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "Candidate(track=" + this.a + ", weight=" + this.b + ", tags=" + this.c + ", isPrimaryGenre=" + this.d + ")";
    }
}
