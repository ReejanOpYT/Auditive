package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vs2 implements zs2 {
    public final cs2 a;

    public vs2(cs2 cs2Var) {
        cs2Var.getClass();
        this.a = cs2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vs2) && ua3.m(this.a, ((vs2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "Album(album=" + this.a + ", badge=null)";
    }
}
