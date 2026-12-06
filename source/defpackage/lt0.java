package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lt0 {
    public final int a;

    public static String a(int i) {
        return gn4.m(i, "CompositingStrategy(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lt0) {
            return this.a == ((lt0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
