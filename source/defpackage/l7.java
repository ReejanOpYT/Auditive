package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l7 implements hz0 {
    public final hz0 a;
    public final float b;

    public l7(float f, hz0 hz0Var) {
        while (hz0Var instanceof l7) {
            hz0Var = ((l7) hz0Var).a;
            f += ((l7) hz0Var).b;
        }
        this.a = hz0Var;
        this.b = f;
    }

    @Override // defpackage.hz0
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l7)) {
            return false;
        }
        l7 l7Var = (l7) obj;
        return this.a.equals(l7Var.a) && this.b == l7Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
