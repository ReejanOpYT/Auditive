package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gn6 {
    public final uj a;
    public long b;

    public gn6(uj ujVar, long j) {
        this.a = ujVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gn6) {
            gn6 gn6Var = (gn6) obj;
            if (this.a == gn6Var.a && j83.a(this.b, gn6Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.a + ", startSize=" + j83.b(this.b) + ")";
    }
}
