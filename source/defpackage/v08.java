package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v08 extends re4 {
    public final float a;

    public v08(float f) {
        this.a = f;
    }

    @Override // defpackage.re4
    public final le4 create() {
        y08 y08Var = new y08();
        y08Var.i = this.a;
        return y08Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v08) && Float.compare(this.a, ((v08) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "zIndex";
        o73Var.c.c(Float.valueOf(this.a), "zIndex");
    }

    public final String toString() {
        return "ZIndexElement(zIndex=" + this.a + ")";
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        ((y08) le4Var).i = this.a;
    }
}
