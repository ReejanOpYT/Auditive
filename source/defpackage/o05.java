package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class o05 extends re4 {
    @Override // defpackage.re4
    public final le4 create() {
        p05 p05Var = new p05();
        p05Var.n = null;
        return p05Var;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof o05);
    }

    public final int hashCode() {
        return 0;
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "overscroll";
        o73Var.c.c(null, "overscrollEffect");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        p05 p05Var = (p05) le4Var;
        mb1 mb1Var = p05Var.n;
        if (mb1Var != null) {
            p05Var.k0(mb1Var);
        }
        p05Var.n = null;
        p05Var.n = null;
    }
}
