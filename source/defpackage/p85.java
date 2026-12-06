package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class p85 implements n90 {
    public static final p85 o = new p85(1.0f, 1.0f);
    public final float i;
    public final float m;
    public final int n;

    static {
        int i = nl7.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public p85(float f, float f2) {
        l5.f(f > 0.0f);
        l5.f(f2 > 0.0f);
        this.i = f;
        this.m = f2;
        this.n = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p85.class == obj.getClass()) {
            p85 p85Var = (p85) obj;
            if (this.i == p85Var.i && this.m == p85Var.m) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.m) + ((Float.floatToRawIntBits(this.i) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.i), Float.valueOf(this.m)};
        int i = nl7.a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
