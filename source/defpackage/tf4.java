package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tf4 {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof tf4) {
            return this.a == ((tf4) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return gn4.o(this.a, "IndirectPointerEventData(packedValue=", ")");
    }
}
