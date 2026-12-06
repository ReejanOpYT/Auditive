package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cj3 extends re4 {
    public final float a;
    public final boolean b;

    public cj3(float f, boolean z) {
        this.a = f;
        this.b = z;
    }

    @Override // defpackage.re4
    public final le4 create() {
        dj3 dj3Var = new dj3();
        dj3Var.i = this.a;
        dj3Var.m = this.b;
        return dj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        cj3 cj3Var = obj instanceof cj3 ? (cj3) obj : null;
        return cj3Var != null && this.a == cj3Var.a && this.b == cj3Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "weight";
        float f = this.a;
        o73Var.b = Float.valueOf(f);
        sr srVar = o73Var.c;
        srVar.c(Float.valueOf(f), "weight");
        srVar.c(Boolean.valueOf(this.b), "fill");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        dj3 dj3Var = (dj3) le4Var;
        dj3Var.i = this.a;
        dj3Var.m = this.b;
    }
}
