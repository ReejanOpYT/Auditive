package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kn7 {
    public final boolean a;
    public final jn7 b;
    public final int c;
    public final p31[] d;
    public int e;
    public final float[] f;
    public final float[] g;
    public final float[] h;

    public kn7(boolean z, jn7 jn7Var) {
        int i;
        this.a = z;
        this.b = jn7Var;
        if (z && jn7Var.equals(jn7.i)) {
            ed0.l("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int iOrdinal = jn7Var.ordinal();
        if (iOrdinal == 0) {
            i = 3;
        } else {
            if (iOrdinal != 1) {
                ed0.b();
                throw null;
            }
            i = 2;
        }
        this.c = i;
        this.d = new p31[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public final void a(long j, float f) {
        int i = (this.e + 1) % 20;
        this.e = i;
        p31[] p31VarArr = this.d;
        p31 p31Var = p31VarArr[i];
        if (p31Var != null) {
            p31Var.a = j;
            p31Var.b = f;
        } else {
            p31 p31Var2 = new p31();
            p31Var2.a = j;
            p31Var2.b = f;
            p31VarArr[i] = p31Var2;
        }
    }

    public final float b() {
        boolean z;
        jn7 jn7Var;
        float[] fArr;
        int i;
        float[] fArr2;
        int i2;
        float f;
        float f2;
        float fSignum;
        int i3 = this.e;
        p31[] p31VarArr = this.d;
        p31 p31Var = p31VarArr[i3];
        if (p31Var == null) {
            return 0.0f;
        }
        int i4 = 0;
        p31 p31Var2 = p31Var;
        do {
            p31 p31Var3 = p31VarArr[i3];
            z = this.a;
            jn7Var = this.b;
            float[] fArr3 = this.f;
            fArr = this.g;
            if (p31Var3 == null) {
                i = i4;
                fArr2 = fArr3;
                i2 = 1;
                f = 0.0f;
            } else {
                long j = p31Var.a;
                i = i4;
                f = 0.0f;
                long j2 = p31Var3.a;
                float f3 = j - j2;
                fArr2 = fArr3;
                i2 = 1;
                float fAbs = Math.abs(j2 - p31Var2.a);
                p31Var2 = (jn7Var == jn7.i || z) ? p31Var3 : p31Var;
                if (f3 <= 100.0f && fAbs <= 40.0f) {
                    fArr2[i] = p31Var3.b;
                    fArr[i] = -f3;
                    if (i3 == 0) {
                        i3 = 20;
                    }
                    i3--;
                    i4 = i + 1;
                }
            }
            i4 = i;
            break;
        } while (i4 < 20);
        if (i4 < this.c) {
            return f;
        }
        int iOrdinal = jn7Var.ordinal();
        if (iOrdinal == 0) {
            try {
                float[] fArr4 = this.h;
                jk6.n(fArr, fArr2, i4, fArr4);
                f2 = fArr4[1];
            } catch (IllegalArgumentException unused) {
                f2 = f;
            }
            fSignum = f2;
        } else {
            if (iOrdinal != i2) {
                ed0.b();
                return f;
            }
            int i5 = i4 - i2;
            float f4 = fArr[i5];
            int i6 = i5;
            float f5 = f;
            while (i6 > 0) {
                int i7 = i6 - 1;
                float f6 = fArr[i7];
                if (f4 != f6) {
                    float f7 = (z ? -fArr2[i7] : fArr2[i6] - fArr2[i7]) / (f4 - f6);
                    float fAbs2 = (Math.abs(f7) * (f7 - (Math.signum(f5) * ((float) Math.sqrt(Math.abs(f5) * 2.0f))))) + f5;
                    if (i6 == i5) {
                        fAbs2 *= 0.5f;
                    }
                    f5 = fAbs2;
                }
                i6--;
                f4 = f6;
            }
            fSignum = Math.signum(f5) * ((float) Math.sqrt(Math.abs(f5) * 2.0f));
        }
        return fSignum * 1000.0f;
    }

    public final float c(float f) {
        if (f <= 0.0f) {
            c43.b("maximumVelocity should be a positive value. You specified=" + f);
        }
        float fB = b();
        if (fB == 0.0f || Float.isNaN(fB)) {
            return 0.0f;
        }
        if (fB <= 0.0f) {
            float f2 = -f;
            if (fB < f2) {
                return f2;
            }
        } else if (fB > f) {
            return f;
        }
        return fB;
    }

    public /* synthetic */ kn7() {
        this(false, jn7.i);
    }

    public kn7(boolean z) {
        this(z, jn7.m);
    }
}
