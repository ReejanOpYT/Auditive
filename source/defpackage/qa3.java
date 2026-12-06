package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class qa3 extends re4 {
    @Override // defpackage.re4
    public final le4 create() {
        sa3 sa3Var = new sa3((byte) 0);
        sa3Var.m = oa3.m;
        sa3Var.n = true;
        return sa3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qa3 ? (qa3) obj : null) != null;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (oa3.m.hashCode() * 31);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        sa3 sa3Var = (sa3) le4Var;
        sa3Var.m = oa3.m;
        sa3Var.n = true;
    }
}
