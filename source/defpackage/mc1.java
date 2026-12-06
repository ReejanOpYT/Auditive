package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mc1 implements jc1 {
    public final float i;
    public final float m;

    public mc1(float f, float f2) {
        this.i = f;
        this.m = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mc1)) {
            return false;
        }
        mc1 mc1Var = (mc1) obj;
        return Float.compare(this.i, mc1Var.i) == 0 && Float.compare(this.m, mc1Var.m) == 0;
    }

    @Override // defpackage.jc1
    public final float getDensity() {
        return this.i;
    }

    @Override // defpackage.jc1
    public final float getFontScale() {
        return this.m;
    }

    public final int hashCode() {
        return Float.hashCode(this.m) + (Float.hashCode(this.i) * 31);
    }

    public final String toString() {
        return "DensityImpl(density=" + this.i + ", fontScale=" + this.m + ")";
    }
}
