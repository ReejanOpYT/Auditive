package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oh3 {
    public static final oh3 a;

    static {
        oh3 oh3Var = new oh3();
        if (hm1.a(0.0f, 0.0f) < 0 || hm1.a(0.0f, 0.0f) < 0 || hm1.a(0.0f, 0.0f) < 0 || hm1.a(0.0f, 0.0f) < 0) {
            b43.a("Layer outsets must be non-negative");
        }
        a = oh3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oh3) && hm1.b(0.0f, 0.0f) && hm1.b(0.0f, 0.0f) && hm1.b(0.0f, 0.0f) && hm1.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + g21.b(0.0f, g21.b(0.0f, Float.hashCode(0.0f) * 31, 31), 31);
    }

    public final String toString() {
        String strC = hm1.c(0.0f);
        String strC2 = hm1.c(0.0f);
        return g21.q(g21.u("LayerOutsets(left=", strC, ", top=", strC2, ", right="), hm1.c(0.0f), ", bottom=", hm1.c(0.0f), ")");
    }
}
