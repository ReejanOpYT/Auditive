package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ta implements ra4 {
    public final t40 a;
    public final t40 b;
    public final int c;

    public ta(t40 t40Var, t40 t40Var2, int i) {
        this.a = t40Var;
        this.b = t40Var2;
        this.c = i;
    }

    @Override // defpackage.ra4
    public final int a(g83 g83Var, long j, int i) {
        int iA = this.b.a(0, g83Var.b());
        return g83Var.b + iA + (-this.a.a(0, i)) + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ta)) {
            return false;
        }
        ta taVar = (ta) obj;
        return this.a.equals(taVar.a) && this.b.equals(taVar.b) && this.c == taVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + g21.b(this.b.a, Float.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
        sb.append(this.a);
        sb.append(", anchorAlignment=");
        sb.append(this.b);
        sb.append(", offset=");
        return oj5.n(sb, this.c, ')');
    }
}
