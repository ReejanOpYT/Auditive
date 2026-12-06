package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f67 {
    public static final f67 c = new f67(rl6.k(0), rl6.k(0));
    public final long a;
    public final long b;

    public f67(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f67)) {
            return false;
        }
        f67 f67Var = (f67) obj;
        return o77.a(this.a, f67Var.a) && o77.a(this.b, f67Var.b);
    }

    public final int hashCode() {
        p77[] p77VarArr = o77.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return gn4.q("TextIndent(firstLine=", o77.d(this.a), ", restLine=", o77.d(this.b), ")");
    }
}
