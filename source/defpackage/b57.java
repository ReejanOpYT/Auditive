package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b57 implements n72, qg2 {
    public final /* synthetic */ jk3 i;

    public b57(jk3 jk3Var) {
        this.i = jk3Var;
    }

    @Override // defpackage.qg2
    public final hg2 a() {
        return this.i;
    }

    @Override // defpackage.n72
    public final float b() {
        return ((Number) this.i.get()).floatValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n72) || !(obj instanceof qg2)) {
            return false;
        }
        return this.i.equals(((qg2) obj).a());
    }

    public final int hashCode() {
        return this.i.hashCode();
    }
}
