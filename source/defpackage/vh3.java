package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vh3 {
    public final int a;
    public final int b;
    public final boolean c;

    public vh3(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh3)) {
            return false;
        }
        vh3 vh3Var = (vh3) obj;
        return this.a == vh3Var.a && this.b == vh3Var.b && this.c == vh3Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + g21.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return oj5.m(")", this.c, g21.r(this.a, this.b, "BidiRun(start=", ", end=", ", isRtl="));
    }
}
