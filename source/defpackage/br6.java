package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class br6 extends p80 {
    public final long a;

    public br6(long j) {
        this.a = j;
    }

    @Override // defpackage.p80
    public final void a(float f, long j, h25 h25Var) {
        pg pgVar = (pg) h25Var;
        pgVar.c(1.0f);
        long jC = this.a;
        if (f != 1.0f) {
            jC = vn0.c(jC, vn0.d(jC) * f);
        }
        pgVar.e(jC);
        if (pgVar.c != null) {
            pgVar.i(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof br6)) {
            return false;
        }
        long j = ((br6) obj).a;
        int i = vn0.h;
        return hi7.a(this.a, j);
    }

    public final int hashCode() {
        int i = vn0.h;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return g21.o("SolidColor(value=", vn0.i(this.a), ")");
    }
}
