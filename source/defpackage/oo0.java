package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oo0 implements d67 {
    public final long a;

    public oo0(long j) {
        this.a = j;
        if (j != 16) {
            return;
        }
        d43.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // defpackage.d67
    public final p80 a() {
        return null;
    }

    @Override // defpackage.d67
    public final float b() {
        return vn0.d(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo0)) {
            return false;
        }
        long j = ((oo0) obj).a;
        int i = vn0.h;
        return hi7.a(this.a, j);
    }

    @Override // defpackage.d67
    /* JADX INFO: renamed from: getColor-0d7_KjU */
    public final long mo22getColor0d7_KjU() {
        return this.a;
    }

    public final int hashCode() {
        int i = vn0.h;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return g21.o("ColorStyle(value=", vn0.i(this.a), ")");
    }
}
