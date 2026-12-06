package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ht7 {
    public final g70 a;
    public final float b;

    public ht7(Rect rect, float f) {
        this.a = new g70(rect);
        this.b = f;
    }

    public final Rect a() {
        g70 g70Var = this.a;
        g70Var.getClass();
        return new Rect(g70Var.a, g70Var.b, g70Var.c, g70Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ht7.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ht7 ht7Var = (ht7) obj;
        return ua3.m(this.a, ht7Var.a) && this.b == ht7Var.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.a + ", density=" + this.b + ')';
    }

    public ht7(g70 g70Var, float f) {
        this.a = g70Var;
        this.b = f;
    }
}
