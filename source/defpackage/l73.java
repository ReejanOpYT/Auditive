package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l73 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public l73(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l73)) {
            return false;
        }
        l73 l73Var = (l73) obj;
        return this.a == l73Var.a && this.b == l73Var.b && this.c == l73Var.c && this.d == l73Var.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sbR = g21.r(this.a, this.b, "InsetsValues(left=", ", top=", ", right=");
        sbR.append(this.c);
        sbR.append(", bottom=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
