package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x45 extends j55 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public x45(float f, float f2, float f3, float f4) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x45)) {
            return false;
        }
        x45 x45Var = (x45) obj;
        return Float.compare(this.c, x45Var.c) == 0 && Float.compare(this.d, x45Var.d) == 0 && Float.compare(this.e, x45Var.e) == 0 && Float.compare(this.f, x45Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + g21.b(this.e, g21.b(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = g21.s("ReflectiveCurveTo(x1=", this.c, ", y1=", this.d, ", x2=");
        sbS.append(this.e);
        sbS.append(", y2=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
