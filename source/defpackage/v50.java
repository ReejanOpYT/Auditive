package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v50 extends xu5 {
    public final xu5 b;
    public final float c;
    public final float d;
    public final int e;

    public v50(xu5 xu5Var, float f, float f2, int i) {
        this.b = xu5Var;
        this.c = f;
        this.d = f2;
        this.e = i;
    }

    @Override // defpackage.xu5
    public final RenderEffect b() {
        return se.i(this.b, this.c, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v50)) {
            return false;
        }
        v50 v50Var = (v50) obj;
        return this.c == v50Var.c && this.d == v50Var.d && this.e == v50Var.e && ua3.m(this.b, v50Var.b);
    }

    public final int hashCode() {
        xu5 xu5Var = this.b;
        return Integer.hashCode(this.e) + g21.b(this.d, g21.b(this.c, (xu5Var != null ? xu5Var.hashCode() : 0) * 31, 31), 31);
    }

    public final String toString() {
        return "BlurEffect(renderEffect=" + this.b + ", radiusX=" + this.c + ", radiusY=" + this.d + ", edgeTreatment=" + yi6.o(this.e) + ")";
    }
}
