package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b97 {
    public final pl4 a;
    public a97 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public float[] g;

    public b97() {
        pl4 pl4Var = b83.a;
        this.a = new pl4();
        this.c = -1L;
        this.d = 0L;
        this.e = 0L;
    }

    public final void a(a97 a97Var, long j, long j2, float[] fArr, long j3) {
        long j4 = a97Var.g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            a97Var.g = j3;
            a97Var.a(a97Var.e, a97Var.f, j, j2, fArr);
        }
    }

    public final boolean b(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (c83.b(j2, this.d)) {
            z = false;
        } else {
            this.d = j2;
            z = true;
        }
        if (!c83.b(j, this.e)) {
            this.e = j;
            z = true;
        }
        if (fArr != null) {
            this.g = fArr;
            z = true;
        }
        long j3 = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (j3 == this.f) {
            return z;
        }
        this.f = j3;
        return true;
    }
}
