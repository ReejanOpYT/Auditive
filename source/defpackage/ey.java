package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ey {
    public final int a;
    public final long b;
    public final int c;

    public ey(int i, int i2, long j) {
        this.a = i;
        this.b = j;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey)) {
            return false;
        }
        ey eyVar = (ey) obj;
        return this.a == eyVar.a && this.b == eyVar.b && this.c == eyVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + gn4.c(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "FlacBlockRef(type=" + this.a + ", bodyStart=" + this.b + ", bodyLen=" + this.c + ")";
    }
}
