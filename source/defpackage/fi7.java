package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fi7 implements Comparable {
    public final int i;

    public /* synthetic */ fi7(int i) {
        this.i = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ua3.x(this.i ^ Integer.MIN_VALUE, ((fi7) obj).i ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fi7) {
            return this.i == ((fi7) obj).i;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i);
    }

    public final String toString() {
        return String.valueOf(((long) this.i) & 4294967295L);
    }
}
