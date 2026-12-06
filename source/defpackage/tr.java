package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tr implements m72 {
    public float i;
    public float m;

    public tr(byte b) {
        switch (b) {
            case 2:
                break;
            default:
                this.i = Math.max(1.0E-7f, Math.abs(0.1f));
                this.m = Math.max(1.0E-4f, 1.0f) * (-4.2f);
                break;
        }
    }

    @Override // defpackage.m72
    public float a() {
        return this.i;
    }

    @Override // defpackage.m72
    public float n(float f, float f2, long j) {
        float f3 = this.m;
        return ((f2 / f3) * ((float) Math.exp((f3 * (j / 1000000)) / 1000.0f))) + (f - (f2 / f3));
    }

    @Override // defpackage.m72
    public long p(float f) {
        return ((long) ((((float) Math.log(this.i / Math.abs(f))) * 1000.0f) / this.m)) * 1000000;
    }

    @Override // defpackage.m72
    public float q(float f, float f2) {
        float fAbs = Math.abs(f2);
        float f3 = this.i;
        if (fAbs <= f3) {
            return f;
        }
        double dLog = Math.log(Math.abs(f3 / f2));
        float f4 = this.m;
        return ((f2 / f4) * ((float) Math.exp((((double) f4) * ((dLog / ((double) f4)) * 1000.0d)) / 1000.0d))) + (f - (f2 / f4));
    }

    @Override // defpackage.m72
    public float t(long j, float f) {
        return f * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.m));
    }
}
