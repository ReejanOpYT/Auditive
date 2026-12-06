package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fk6 {
    public final String a;
    public final boolean b;
    public final int c;

    public fk6(int i, String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fk6)) {
            return false;
        }
        fk6 fk6Var = (fk6) obj;
        return ua3.m(this.a, fk6Var.a) && this.b == fk6Var.b && this.c == fk6Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + gn4.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareLine(text=");
        sb.append(this.a);
        sb.append(", isRtl=");
        sb.append(this.b);
        sb.append(", originalIndex=");
        return gn4.n(this.c, ")", sb);
    }
}
