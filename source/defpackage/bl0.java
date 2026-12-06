package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bl0 {
    public final byte a;
    public final String b;
    public final String c;
    public final String d;
    public final float[] e;

    /* JADX WARN: Multi-variable type inference failed */
    public bl0(int i, String str, String str2, String str3, float[] fArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = fArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bl0)) {
            return false;
        }
        bl0 bl0Var = (bl0) obj;
        return this.a == bl0Var.a && this.b.equals(bl0Var.b) && this.c.equals(bl0Var.c) && this.d.equals(bl0Var.d) && this.e.equals(bl0Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + gn4.d(gn4.d(gn4.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        String string = Arrays.toString(this.e);
        StringBuilder sb = new StringBuilder("ClarityPreset(index=");
        sb.append((int) this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", displayName=");
        g21.x(sb, this.c, ", description=", this.d, ", trimsDb=");
        return oj5.o(sb, string, ")");
    }
}
