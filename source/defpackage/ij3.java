package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ij3 extends re4 {
    public final bt6 a;
    public final bt6 b;
    public final bt6 c;

    public ij3(bt6 bt6Var, bt6 bt6Var2, bt6 bt6Var3) {
        this.a = bt6Var;
        this.b = bt6Var2;
        this.c = bt6Var3;
    }

    @Override // defpackage.re4
    public final le4 create() {
        jj3 jj3Var = new jj3();
        jj3Var.i = this.a;
        jj3Var.m = this.b;
        jj3Var.n = this.c;
        return jj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij3)) {
            return false;
        }
        ij3 ij3Var = (ij3) obj;
        return this.a.equals(ij3Var.a) && this.b.equals(ij3Var.b) && this.c.equals(ij3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "animateItem";
        sr srVar = o73Var.c;
        srVar.c(this.a, "fadeInSpec");
        srVar.c(this.b, "placementSpec");
        srVar.c(this.c, "fadeOutSpec");
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.a + ", placementSpec=" + this.b + ", fadeOutSpec=" + this.c + ")";
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        jj3 jj3Var = (jj3) le4Var;
        jj3Var.i = this.a;
        jj3Var.m = this.b;
        jj3Var.n = this.c;
    }
}
