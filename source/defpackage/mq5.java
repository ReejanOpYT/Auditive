package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mq5 implements mn6 {
    public final dn6 a;

    public mq5(dn6 dn6Var) {
        this.a = dn6Var;
    }

    @Override // defpackage.mn6
    public final Object b(fq5 fq5Var) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mq5) {
            return this.a.equals(((mq5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
