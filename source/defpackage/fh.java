package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fh implements lh5 {
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public fh(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!fh.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.b == ((fh) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return gn4.m(this.b, "AndroidPointerIcon(type=", ")");
    }
}
