package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class s40 implements ha {
    public final float a;

    public s40(float f) {
        this.a = f;
    }

    @Override // defpackage.ha
    public final int a(int i, int i2, th3 th3Var) {
        float f = (i2 - i) / 2.0f;
        th3 th3Var2 = th3.i;
        float f2 = this.a;
        if (th3Var != th3Var2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s40) && Float.compare(this.a, ((s40) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Horizontal(bias=" + this.a + ")";
    }
}
