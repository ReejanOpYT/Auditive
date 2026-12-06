package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ei7 implements Comparable {
    public final byte i;

    public /* synthetic */ ei7(byte b) {
        this.i = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return ua3.x(this.i & 255, ((ei7) obj).i & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ei7) {
            return this.i == ((ei7) obj).i;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.i);
    }

    public final String toString() {
        return String.valueOf(this.i & 255);
    }
}
