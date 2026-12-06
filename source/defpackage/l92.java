package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l92 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public l92(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l92)) {
            return false;
        }
        l92 l92Var = (l92) obj;
        return Float.compare(this.a, l92Var.a) == 0 && Float.compare(this.b, l92Var.b) == 0 && Float.compare(this.c, l92Var.c) == 0 && Float.compare(this.d, l92Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + g21.b(this.c, g21.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = g21.s("FluidCopy(centreX=", this.a, ", centreY=", this.b, ", side=");
        sbS.append(this.c);
        sbS.append(", angle=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
