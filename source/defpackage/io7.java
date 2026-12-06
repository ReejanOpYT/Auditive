package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class io7 implements n90 {
    public static final io7 p = new io7(0, 0, 0, 1.0f);
    public final int i;
    public final int m;
    public final int n;
    public final float o;

    static {
        int i = nl7.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
    }

    public io7(int i, int i2, int i3, float f) {
        this.i = i;
        this.m = i2;
        this.n = i3;
        this.o = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof io7) {
            io7 io7Var = (io7) obj;
            if (this.i == io7Var.i && this.m == io7Var.m && this.n == io7Var.n && this.o == io7Var.o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.o) + ((((((217 + this.i) * 31) + this.m) * 31) + this.n) * 31);
    }
}
