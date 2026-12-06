package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j86 {
    public final float a;
    public final float b;

    public j86(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j86)) {
            return false;
        }
        return hm1.b(0.0f, 0.0f) && hm1.b(0.0f, 0.0f) && hm1.b(0.0f, 0.0f) && hm1.b(this.a, ((j86) obj).a) && hm1.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + g21.b(this.a, g21.b(0.0f, g21.b(0.0f, Float.hashCode(0.0f) * 31, 31), 31), 31);
    }
}
