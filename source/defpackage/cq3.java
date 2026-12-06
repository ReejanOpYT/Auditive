package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cq3 extends dq3 {
    public final l31 a;

    public cq3(l31 l31Var) {
        this.a = l31Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cq3.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((cq3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (cq3.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.a + '}';
    }
}
