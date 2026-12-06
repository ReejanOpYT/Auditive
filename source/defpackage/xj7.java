package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class xj7 extends re4 {
    public final float a;
    public final float b;

    public xj7(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.re4
    public final le4 create() {
        yj7 yj7Var = new yj7();
        yj7Var.i = this.a;
        yj7Var.m = this.b;
        return yj7Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xj7)) {
            return false;
        }
        xj7 xj7Var = (xj7) obj;
        return hm1.b(this.a, xj7Var.a) && hm1.b(this.b, xj7Var.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "defaultMinSize";
        sr srVar = o73Var.c;
        srVar.c(new hm1(this.a), "minWidth");
        srVar.c(new hm1(this.b), "minHeight");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        yj7 yj7Var = (yj7) le4Var;
        yj7Var.i = this.a;
        yj7Var.m = this.b;
    }
}
