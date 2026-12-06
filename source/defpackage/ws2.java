package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ws2 implements zs2 {
    public final ds2 a;

    public ws2(ds2 ds2Var) {
        ds2Var.getClass();
        this.a = ds2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ws2) && ua3.m(this.a, ((ws2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "Artist(artist=" + this.a + ", badge=null)";
    }
}
