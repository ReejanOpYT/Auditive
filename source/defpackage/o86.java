package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o86 {
    public final cw5 a;
    public final int b;
    public final long c;

    public o86(cw5 cw5Var, int i, long j) {
        this.a = cw5Var;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o86)) {
            return false;
        }
        o86 o86Var = (o86) obj;
        return this.a == o86Var.a && this.b == o86Var.b && this.c == o86Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + g21.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo(direction=");
        sb.append(this.a);
        sb.append(", offset=");
        sb.append(this.b);
        sb.append(", selectableId=");
        return g21.m(this.c, ")", sb);
    }
}
