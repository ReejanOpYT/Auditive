package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pu4 {
    public static final ou4 Companion = new ou4();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public pu4(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu4)) {
            return false;
        }
        pu4 pu4Var = (pu4) obj;
        return this.a == pu4Var.a && this.b == pu4Var.b && this.c == pu4Var.c && this.d == pu4Var.d && this.e == pu4Var.e && this.f == pu4Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + g21.c(this.e, g21.c(this.d, g21.c(this.c, g21.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = g21.r(this.a, this.b, "NotificationPalette(primary=", ", onPrimary=", ", surface=");
        gn4.A(sbR, this.c, ", onSurface=", this.d, ", onSurfaceVariant=");
        sbR.append(this.e);
        sbR.append(", tertiary=");
        sbR.append(this.f);
        sbR.append(")");
        return sbR.toString();
    }
}
