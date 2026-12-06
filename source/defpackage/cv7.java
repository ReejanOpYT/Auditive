package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class cv7 extends re4 {
    public final he1 a;
    public final gg2 b;
    public final Object c;
    public final String d;

    public cv7(he1 he1Var, gg2 gg2Var, Object obj, String str) {
        this.a = he1Var;
        this.b = gg2Var;
        this.c = obj;
        this.d = str;
    }

    @Override // defpackage.re4
    public final le4 create() {
        ev7 ev7Var = new ev7();
        ev7Var.i = this.a;
        ev7Var.m = this.b;
        return ev7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cv7.class != obj.getClass()) {
            return false;
        }
        cv7 cv7Var = (cv7) obj;
        return this.a == cv7Var.a && this.c.equals(cv7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + gn4.e(this.a.hashCode() * 31, 31, false);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = this.d;
        sr srVar = o73Var.c;
        srVar.c(this.c, "align");
        srVar.c(Boolean.FALSE, "unbounded");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        ev7 ev7Var = (ev7) le4Var;
        ev7Var.i = this.a;
        ev7Var.m = this.b;
    }
}
