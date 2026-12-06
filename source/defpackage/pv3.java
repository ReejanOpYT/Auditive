package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pv3 {
    public final bv3 a;
    public final float b;

    public pv3(bv3 bv3Var, float f) {
        this.a = bv3Var;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pv3)) {
            return false;
        }
        pv3 pv3Var = (pv3) obj;
        return this.a == pv3Var.a && Float.compare(this.b, pv3Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LoudnessSettings(mode=" + this.a + ", preampDb=" + this.b + ")";
    }

    public /* synthetic */ pv3() {
        this(bv3.OFF, 0.0f);
    }
}
