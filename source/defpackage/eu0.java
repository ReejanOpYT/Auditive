package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eu0 implements zl7 {
    public final sf2 a;

    public eu0(sf2 sf2Var) {
        this.a = sf2Var;
    }

    @Override // defpackage.zl7
    public final Object a(y55 y55Var) {
        return this.a.invoke(y55Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eu0) && ua3.m(this.a, ((eu0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + ")";
    }
}
