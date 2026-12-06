package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class aq3 extends dq3 {
    public final l31 a = l31.c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aq3.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((aq3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (aq3.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.a + '}';
    }
}
