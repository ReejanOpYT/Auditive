package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class b33 extends re4 {
    public final n83 a;
    public final d33 b;

    public b33(n83 n83Var, d33 d33Var) {
        this.a = n83Var;
        this.b = d33Var;
    }

    @Override // defpackage.re4
    public final le4 create() {
        mb1 mb1VarA = this.b.a(this.a);
        c33 c33Var = new c33();
        c33Var.n = mb1VarA;
        c33Var.j0(mb1VarA);
        return c33Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b33)) {
            return false;
        }
        b33 b33Var = (b33) obj;
        return ua3.m(this.a, b33Var.a) && ua3.m(this.b, b33Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "indication";
        sr srVar = o73Var.c;
        srVar.c(this.a, "interactionSource");
        srVar.c(this.b, "indication");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        c33 c33Var = (c33) le4Var;
        mb1 mb1VarA = this.b.a(this.a);
        c33Var.k0(c33Var.n);
        c33Var.n = mb1VarA;
        c33Var.j0(mb1VarA);
    }
}
