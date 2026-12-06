package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a55 extends j55 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public a55(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a55)) {
            return false;
        }
        a55 a55Var = (a55) obj;
        return Float.compare(this.c, a55Var.c) == 0 && Float.compare(this.d, a55Var.d) == 0 && Float.compare(this.e, a55Var.e) == 0 && Float.compare(this.f, a55Var.f) == 0 && Float.compare(this.g, a55Var.g) == 0 && Float.compare(this.h, a55Var.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + g21.b(this.g, g21.b(this.f, g21.b(this.e, g21.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = g21.s("RelativeCurveTo(dx1=", this.c, ", dy1=", this.d, ", dx2=");
        sbS.append(this.e);
        sbS.append(", dy2=");
        sbS.append(this.f);
        sbS.append(", dx3=");
        sbS.append(this.g);
        sbS.append(", dy3=");
        sbS.append(this.h);
        sbS.append(")");
        return sbS.toString();
    }
}
