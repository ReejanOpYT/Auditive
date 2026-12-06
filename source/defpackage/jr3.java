package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jr3 implements nr3 {
    public final int a;
    public final int b;
    public final String c;

    public jr3(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jr3)) {
            return false;
        }
        jr3 jr3Var = (jr3) obj;
        return this.a == jr3Var.a && this.b == jr3Var.b && this.c.equals(jr3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + g21.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return oj5.o(g21.r(this.a, this.b, "Copying(done=", ", total=", ", currentName="), this.c, ")");
    }
}
