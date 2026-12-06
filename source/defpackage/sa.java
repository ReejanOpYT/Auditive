package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sa implements qa4 {
    public final s40 a;
    public final s40 b;
    public final int c;

    public sa(s40 s40Var, s40 s40Var2, int i) {
        this.a = s40Var;
        this.b = s40Var2;
        this.c = i;
    }

    @Override // defpackage.qa4
    public final int a(g83 g83Var, long j, int i, th3 th3Var) {
        int iA = this.b.a(0, g83Var.d(), th3Var);
        int i2 = -this.a.a(0, i, th3Var);
        th3 th3Var2 = th3.i;
        int i3 = this.c;
        if (th3Var != th3Var2) {
            i3 = -i3;
        }
        return g83Var.a + iA + i2 + i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa)) {
            return false;
        }
        sa saVar = (sa) obj;
        return this.a.equals(saVar.a) && this.b.equals(saVar.b) && this.c == saVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + g21.b(this.b.a, Float.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(menuAlignment=");
        sb.append(this.a);
        sb.append(", anchorAlignment=");
        sb.append(this.b);
        sb.append(", offset=");
        return oj5.n(sb, this.c, ')');
    }
}
