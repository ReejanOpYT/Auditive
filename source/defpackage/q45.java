package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q45 extends j55 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public q45(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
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
        if (!(obj instanceof q45)) {
            return false;
        }
        q45 q45Var = (q45) obj;
        return Float.compare(this.c, q45Var.c) == 0 && Float.compare(this.d, q45Var.d) == 0 && Float.compare(this.e, q45Var.e) == 0 && this.f == q45Var.f && this.g == q45Var.g && Float.compare(this.h, q45Var.h) == 0 && Float.compare(this.i, q45Var.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + g21.b(this.h, gn4.e(gn4.e(g21.b(this.e, g21.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbS = g21.s("ArcTo(horizontalEllipseRadius=", this.c, ", verticalEllipseRadius=", this.d, ", theta=");
        sbS.append(this.e);
        sbS.append(", isMoreThanHalf=");
        sbS.append(this.f);
        sbS.append(", isPositiveArc=");
        sbS.append(this.g);
        sbS.append(", arcStartX=");
        sbS.append(this.h);
        sbS.append(", arcStartY=");
        sbS.append(this.i);
        sbS.append(")");
        return sbS.toString();
    }
}
