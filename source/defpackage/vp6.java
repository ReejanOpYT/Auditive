package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vp6 implements uq1 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public vp6(int i) {
        this.a = i;
    }

    @Override // defpackage.il
    public final zm7 a(fh7 fh7Var) {
        return new pt3(this.a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof vp6) && ((vp6) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a;
    }
}
