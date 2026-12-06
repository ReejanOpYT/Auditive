package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ey5 {
    public final long a = vn0.g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey5)) {
            return false;
        }
        long j = ((ey5) obj).a;
        int i = vn0.h;
        return hi7.a(this.a, j);
    }

    public final int hashCode() {
        int i = vn0.h;
        return Long.hashCode(this.a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) vn0.i(this.a)) + ", rippleAlpha=null)";
    }
}
