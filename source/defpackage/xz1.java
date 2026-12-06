package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xz1 {
    public final h02 a;
    public final String b;
    public final int c;
    public final int d;
    public final List e;

    public xz1(h02 h02Var, String str, int i, int i2, List list) {
        this.a = h02Var;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xz1)) {
            return false;
        }
        xz1 xz1Var = (xz1) obj;
        return this.a == xz1Var.a && this.b.equals(xz1Var.b) && this.c == xz1Var.c && this.d == xz1Var.d && this.e.equals(xz1Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + g21.c(this.d, g21.c(this.c, gn4.d(this.a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExternalImportResult(source=");
        sb.append(this.a);
        sb.append(", suggestedTitle=");
        sb.append(this.b);
        sb.append(", totalRows=");
        gn4.A(sb, this.c, ", matchedCount=", this.d, ", tracks=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
