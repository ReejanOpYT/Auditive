package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y86 {
    public final uo2 a;
    public final long b;
    public final x86 c;
    public final boolean d;

    public y86(uo2 uo2Var, long j, x86 x86Var, boolean z) {
        this.a = uo2Var;
        this.b = j;
        this.c = x86Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y86)) {
            return false;
        }
        y86 y86Var = (y86) obj;
        return this.a == y86Var.a && pv4.b(this.b, y86Var.b) && this.c == y86Var.c && this.d == y86Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + gn4.c(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.a + ", position=" + pv4.g(this.b) + ", anchor=" + this.c + ", visible=" + this.d + ")";
    }
}
