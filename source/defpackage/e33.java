package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e33 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof e33) {
            return this.a == ((e33) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return gn4.m(this.a, "IndirectPointerEventPrimaryDirectionalMotionAxis(value=", ")");
    }
}
