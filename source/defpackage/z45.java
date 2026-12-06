package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z45 extends j55 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public z45(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z45)) {
            return false;
        }
        z45 z45Var = (z45) obj;
        return Float.compare(this.c, z45Var.c) == 0 && Float.compare(this.d, z45Var.d) == 0 && Float.compare(this.e, z45Var.e) == 0 && this.f == z45Var.f && this.g == z45Var.g && Float.compare(this.h, z45Var.h) == 0 && Float.compare(this.i, z45Var.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + g21.b(this.h, gn4.e(gn4.e(g21.b(this.e, g21.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbS = g21.s("RelativeArcTo(horizontalEllipseRadius=", this.c, ", verticalEllipseRadius=", this.d, ", theta=");
        sbS.append(this.e);
        sbS.append(", isMoreThanHalf=");
        sbS.append(this.f);
        sbS.append(", isPositiveArc=");
        sbS.append(this.g);
        sbS.append(", arcStartDx=");
        sbS.append(this.h);
        sbS.append(", arcStartDy=");
        sbS.append(this.i);
        sbS.append(")");
        return sbS.toString();
    }
}
