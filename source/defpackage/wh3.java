package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class wh3 extends re4 {
    public final Object a;

    public wh3(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.re4
    public final le4 create() {
        xh3 xh3Var = new xh3();
        xh3Var.i = this.a;
        return xh3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wh3) && this.a.equals(((wh3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "layoutId";
        o73Var.b = this.a;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.a + ")";
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        ((xh3) le4Var).i = this.a;
    }
}
