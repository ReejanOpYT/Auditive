package defpackage;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class c73 {
    public static final c73 e = new c73(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public c73(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static c73 a(c73 c73Var, c73 c73Var2) {
        return b(Math.max(c73Var.a, c73Var2.a), Math.max(c73Var.b, c73Var2.b), Math.max(c73Var.c, c73Var2.c), Math.max(c73Var.d, c73Var2.d));
    }

    public static c73 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new c73(i, i2, i3, i4);
    }

    public static c73 c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return Insets.of(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c73.class != obj.getClass()) {
            return false;
        }
        c73 c73Var = (c73) obj;
        return this.d == c73Var.d && this.a == c73Var.a && this.c == c73Var.c && this.b == c73Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return oj5.n(sb, this.d, '}');
    }
}
