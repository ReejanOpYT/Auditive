package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kj3 {
    public final int a;
    public final int b;

    public kj3(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (!(i >= 0)) {
            f43.a("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        f43.a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj3)) {
            return false;
        }
        kj3 kj3Var = (kj3) obj;
        return this.a == kj3Var.a && this.b == kj3Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return gn4.k(this.a, this.b, "Interval(start=", ", end=", ")");
    }
}
