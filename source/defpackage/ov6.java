package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ov6 implements ql {
    public final String a;

    public final boolean equals(Object obj) {
        if (obj instanceof ov6) {
            return this.a.equals(((ov6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return g21.o("StringAnnotation(value=", this.a, ")");
    }
}
