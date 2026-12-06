package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class w90 {
    public final float a;
    public final float b;
    public final float c;

    public w90(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof w90)) {
            return false;
        }
        w90 w90Var = (w90) obj;
        return hm1.b(this.a, w90Var.a) && hm1.b(this.b, w90Var.b) && hm1.b(0.0f, 0.0f) && hm1.b(this.c, w90Var.c) && hm1.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + g21.b(this.c, g21.b(0.0f, g21.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }
}
