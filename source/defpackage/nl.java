package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nl extends ol {
    public float a;
    public float b;
    public float c;
    public float d;

    public nl(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.ol
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.d;
    }

    @Override // defpackage.ol
    public final int b() {
        return 4;
    }

    @Override // defpackage.ol
    public final ol c() {
        return new nl(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.ol
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override // defpackage.ol
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
            return;
        }
        if (i == 1) {
            this.b = f;
        } else if (i == 2) {
            this.c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nl)) {
            return false;
        }
        nl nlVar = (nl) obj;
        return nlVar.a == this.a && nlVar.b == this.b && nlVar.c == this.c && nlVar.d == this.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + g21.b(this.c, g21.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        StringBuilder sbS = g21.s("AnimationVector4D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbS.append(f3);
        sbS.append(", v4 = ");
        sbS.append(f4);
        return sbS.toString();
    }
}
