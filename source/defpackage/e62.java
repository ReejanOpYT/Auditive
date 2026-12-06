package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class e62 extends re4 {
    public final he1 a;
    public final float b;
    public final String c;

    public e62(he1 he1Var, float f, String str) {
        this.a = he1Var;
        this.b = f;
        this.c = str;
    }

    @Override // defpackage.re4
    public final le4 create() {
        f62 f62Var = new f62();
        f62Var.i = this.a;
        f62Var.m = this.b;
        return f62Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e62)) {
            return false;
        }
        e62 e62Var = (e62) obj;
        return this.a == e62Var.a && this.b == e62Var.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = this.c;
        o73Var.c.c(Float.valueOf(this.b), "fraction");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        f62 f62Var = (f62) le4Var;
        f62Var.i = this.a;
        f62Var.m = this.b;
    }
}
