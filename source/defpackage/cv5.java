package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cv5 implements l62 {
    public final int a;
    public final dh7 b;
    public final av5 c;
    public final long d;

    public cv5(int i, dh7 dh7Var, av5 av5Var, long j) {
        this.a = i;
        this.b = dh7Var;
        this.c = av5Var;
        this.d = j;
    }

    @Override // defpackage.il
    public final xm7 a(fh7 fh7Var) {
        return new en7(this.a, this.b.a(fh7Var), this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cv5) {
            cv5 cv5Var = (cv5) obj;
            if (cv5Var.a == this.a && cv5Var.b.equals(this.b) && cv5Var.c == this.c && cv5Var.d == this.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a * 31)) * 31)) * 31);
    }
}
