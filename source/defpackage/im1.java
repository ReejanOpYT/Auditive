package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class im1 implements iz0 {
    public final float a;

    public im1(float f) {
        this.a = f;
    }

    @Override // defpackage.iz0
    public final float a(long j, jc1 jc1Var) {
        return jc1Var.mo16toPx0680j_4(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof im1) && hm1.b(this.a, ((im1) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + ".dp)";
    }
}
