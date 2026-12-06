package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t55 implements iz0 {
    public final float a;

    public t55(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            f43.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // defpackage.iz0
    public final float a(long j, jc1 jc1Var) {
        return (this.a / 100.0f) * en6.c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t55) && Float.compare(this.a, ((t55) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
