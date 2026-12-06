package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class mv0 {
    public final io0 a;
    public final io0 b;
    public final io0 c;
    public final float[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    public mv0(io0 io0Var, io0 io0Var2, int i) {
        io0 io0VarG = l5.t(io0Var.b, 12884901888L) ? ua3.g(io0Var) : io0Var;
        io0 io0VarG2 = l5.t(io0Var2.b, 12884901888L) ? ua3.g(io0Var2) : io0Var2;
        float[] fArrA = m35.A;
        float[] fArr = null;
        if (i == 3) {
            boolean zT = l5.t(io0Var.b, 12884901888L);
            boolean zT2 = l5.t(io0Var2.b, 12884901888L);
            if ((!zT || !zT2) && (zT || zT2)) {
                qr7 qr7Var = ((zx5) (zT ? io0Var : io0Var2)).d;
                float[] fArrA2 = zT ? qr7Var.a() : fArrA;
                fArrA = zT2 ? qr7Var.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(io0Var2, io0VarG, io0VarG2, fArr);
    }

    public long a(long j) {
        float fH = vn0.h(j);
        float fG = vn0.g(j);
        float fE = vn0.e(j);
        float fD = vn0.d(j);
        io0 io0Var = this.b;
        long jD = io0Var.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = io0Var.e(fH, fG, fE);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.c.f(f, f2, fE2, fD, this.a);
    }

    public mv0(io0 io0Var, io0 io0Var2, io0 io0Var3, float[] fArr) {
        this.a = io0Var;
        this.b = io0Var2;
        this.c = io0Var3;
        this.d = fArr;
    }
}
