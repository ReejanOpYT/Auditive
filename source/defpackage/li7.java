package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class li7 implements Comparable {
    public final short i;

    public /* synthetic */ li7(short s) {
        this.i = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return ua3.x(this.i & 65535, ((li7) obj).i & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof li7) {
            return this.i == ((li7) obj).i;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.i);
    }

    public final String toString() {
        return String.valueOf(this.i & 65535);
    }
}
