package defpackage;

import java.util.Map;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ir3 {
    public final int a;
    public final int b;
    public final int c;
    public final Map d;
    public final int e;
    public final long f;
    public final int g;
    public final boolean h;

    public ir3(int i, int i2, int i3, Map map, int i4, long j, int i5, int i6) {
        i = (i6 & 1) != 0 ? 0 : i;
        i2 = (i6 & 2) != 0 ? 0 : i2;
        i3 = (i6 & 4) != 0 ? 0 : i3;
        map = (i6 & 8) != 0 ? qt1.i : map;
        i4 = (i6 & 16) != 0 ? 0 : i4;
        j = (i6 & 32) != 0 ? 0L : j;
        i5 = (i6 & 64) != 0 ? 0 : i5;
        boolean z = (i6 & Token.CASE) == 0;
        map.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = map;
        this.e = i4;
        this.f = j;
        this.g = i5;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ir3)) {
            return false;
        }
        ir3 ir3Var = (ir3) obj;
        return this.a == ir3Var.a && this.b == ir3Var.b && this.c == ir3Var.c && this.d.equals(ir3Var.d) && this.e == ir3Var.e && this.f == ir3Var.f && this.g == ir3Var.g && this.h == ir3Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + g21.c(this.g, gn4.c(g21.c(this.e, (this.d.hashCode() + g21.c(this.c, g21.c(this.b, Integer.hashCode(this.a) * 31, 31), 31)) * 31, 31), 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sbR = g21.r(this.a, this.b, "ImportReport(added=", ", updated=", ", unchanged=");
        sbR.append(this.c);
        sbR.append(", unsupported=");
        sbR.append(this.d);
        sbR.append(", failed=");
        sbR.append(this.e);
        sbR.append(", bytesCopied=");
        sbR.append(this.f);
        sbR.append(", unreachableFolders=");
        sbR.append(this.g);
        sbR.append(", outOfSpace=");
        sbR.append(this.h);
        sbR.append(")");
        return sbR.toString();
    }
}
