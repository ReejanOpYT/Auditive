package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lz5 {
    public float a = 0.0f;
    public boolean b = true;
    public o90 c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz5)) {
            return false;
        }
        lz5 lz5Var = (lz5) obj;
        return Float.compare(this.a, lz5Var.a) == 0 && this.b == lz5Var.b && ua3.m(this.c, lz5Var.c);
    }

    public final int hashCode() {
        int iE = gn4.e(Float.hashCode(this.a) * 31, 31, this.b);
        o90 o90Var = this.c;
        return (iE + (o90Var == null ? 0 : o90Var.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ", flowLayoutData=null)";
    }
}
