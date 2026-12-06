package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rc1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;

    public rc1(int i, int i2, int i3, boolean z, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc1)) {
            return false;
        }
        rc1 rc1Var = (rc1) obj;
        return this.a == rc1Var.a && this.b == rc1Var.b && this.c == rc1Var.c && this.d == rc1Var.d && this.e == rc1Var.e && this.f == rc1Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + g21.c(this.e, g21.c(this.d, g21.c(this.c, g21.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = g21.r(this.a, this.b, "DerivedCardColors(backgroundColor=", ", lyricsTextColor=", ", secondaryTextColor=");
        gn4.A(sbR, this.c, ", brandTextColor=", this.d, ", dividerColor=");
        sbR.append(this.e);
        sbR.append(", isDarkBackground=");
        sbR.append(this.f);
        sbR.append(")");
        return sbR.toString();
    }
}
