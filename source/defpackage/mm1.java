package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mm1 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mm1) && hm1.b(10.0f, 10.0f) && hm1.b(40.0f, 40.0f) && hm1.b(10.0f, 10.0f) && hm1.b(40.0f, 40.0f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + g21.b(40.0f, g21.b(10.0f, g21.b(40.0f, Float.hashCode(10.0f) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strC = hm1.c(10.0f);
        String strC2 = hm1.c(40.0f);
        return g21.q(g21.u("DpTouchBoundsExpansion(start=", strC, ", top=", strC2, ", end="), hm1.c(10.0f), ", bottom=", hm1.c(40.0f), ", isLayoutDirectionAware=true)");
    }
}
