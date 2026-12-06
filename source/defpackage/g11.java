package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g11 {
    public final String a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public g11(int i, int i2, String str, ArrayList arrayList) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g11)) {
            return false;
        }
        g11 g11Var = (g11) obj;
        return this.a.equals(g11Var.a) && this.b == g11Var.b && this.c == g11Var.c && this.d.equals(g11Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + g21.c(this.c, g21.c(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = oj5.r(this.b, "CsvImportResult(suggestedTitle=", this.a, ", totalRows=", ", matchedCount=");
        sbR.append(this.c);
        sbR.append(", tracks=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
