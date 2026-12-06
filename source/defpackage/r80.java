package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r80 implements d67 {
    public final zi6 a;
    public final float b;

    public r80(zi6 zi6Var, float f) {
        this.a = zi6Var;
        this.b = f;
    }

    @Override // defpackage.d67
    public final p80 a() {
        return this.a;
    }

    @Override // defpackage.d67
    public final float b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r80)) {
            return false;
        }
        r80 r80Var = (r80) obj;
        return this.a.equals(r80Var.a) && Float.compare(this.b, r80Var.b) == 0;
    }

    @Override // defpackage.d67
    /* JADX INFO: renamed from: getColor-0d7_KjU */
    public final long mo22getColor0d7_KjU() {
        int i = vn0.h;
        return vn0.g;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BrushStyle(value=" + this.a + ", alpha=" + this.b + ")";
    }
}
