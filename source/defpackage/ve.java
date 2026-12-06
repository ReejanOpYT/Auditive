package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ve {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ve(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ve) {
            return this.a == ((ve) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return gn4.m(this.a, "AndroidContentDataType(androidAutofillType=", ")");
    }
}
