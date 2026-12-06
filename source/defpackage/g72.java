package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g72 {
    public final float a;
    public final jc1 b;
    public final float c;

    public g72(float f, jc1 jc1Var) {
        this.a = f;
        this.b = jc1Var;
        float density = jc1Var.getDensity();
        float f2 = h72.a;
        this.c = density * 386.0878f * 160.0f * 0.84f;
    }

    public final f72 a(float f) {
        double dB = b(f);
        double d = h72.a;
        double d2 = d - 1.0d;
        return new f72(f, (float) (Math.exp((d / d2) * dB) * ((double) (this.a * this.c))), (long) (Math.exp(dB / d2) * 1000.0d));
    }

    public final double b(float f) {
        float[] fArr = uf.a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.a * this.c)));
    }
}
