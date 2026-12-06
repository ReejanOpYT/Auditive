package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class ja3 extends re4 {
    @Override // defpackage.re4
    public final le4 create() {
        ka3 ka3Var = new ka3((byte) 0);
        ka3Var.m = oa3.i;
        ka3Var.n = true;
        return ka3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ja3 ? (ja3) obj : null) != null;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (oa3.i.hashCode() * 31);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        ka3 ka3Var = (ka3) le4Var;
        ka3Var.m = oa3.i;
        ka3Var.n = true;
    }
}
