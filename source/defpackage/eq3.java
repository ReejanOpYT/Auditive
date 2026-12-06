package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eq3 {
    public final Object a;

    public eq3(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eq3) && this.a == ((eq3) obj).a;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 31) + 1520230490;
    }
}
