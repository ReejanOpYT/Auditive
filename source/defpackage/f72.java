package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f72 {
    public final float a;
    public final float b;
    public final long c;

    public f72(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f72)) {
            return false;
        }
        f72 f72Var = (f72) obj;
        return Float.compare(this.a, f72Var.a) == 0 && Float.compare(this.b, f72Var.b) == 0 && this.c == f72Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + g21.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return g21.m(this.c, ")", g21.s("FlingInfo(initialVelocity=", this.a, ", distance=", this.b, ", duration="));
    }
}
