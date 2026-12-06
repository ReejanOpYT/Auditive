package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e77 {
    public final long a;
    public final long b;

    public e77(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e77)) {
            return false;
        }
        e77 e77Var = (e77) obj;
        long j = e77Var.a;
        int i = vn0.h;
        return hi7.a(this.a, j) && hi7.a(this.b, e77Var.b);
    }

    public final int hashCode() {
        int i = vn0.h;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return gn4.q("SelectionColors(selectionHandleColor=", vn0.i(this.a), ", selectionBackgroundColor=", vn0.i(this.b), ")");
    }
}
