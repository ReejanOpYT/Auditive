package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ys2 implements zs2 {
    public final ut2 a;
    public final String b;

    public ys2(ut2 ut2Var, String str) {
        ut2Var.getClass();
        this.a = ut2Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ys2)) {
            return false;
        }
        ys2 ys2Var = (ys2) obj;
        return ua3.m(this.a, ys2Var.a) && ua3.m(this.b, ys2Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Track(track=" + this.a + ", badge=" + this.b + ")";
    }
}
