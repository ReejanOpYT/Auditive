package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ne7 implements n90 {
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public final int i;
    public final pd7 m;
    public final boolean n;
    public final int[] o;
    public final boolean[] p;

    static {
        int i = nl7.a;
        q = Integer.toString(0, 36);
        r = Integer.toString(1, 36);
        s = Integer.toString(3, 36);
        t = Integer.toString(4, 36);
    }

    public ne7(pd7 pd7Var, boolean z, int[] iArr, boolean[] zArr) {
        int i = pd7Var.i;
        this.i = i;
        boolean z2 = false;
        l5.f(i == iArr.length && i == zArr.length);
        this.m = pd7Var;
        if (z && i > 1) {
            z2 = true;
        }
        this.n = z2;
        this.o = (int[]) iArr.clone();
        this.p = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ne7.class != obj.getClass()) {
            return false;
        }
        ne7 ne7Var = (ne7) obj;
        return this.n == ne7Var.n && this.m.equals(ne7Var.m) && Arrays.equals(this.o, ne7Var.o) && Arrays.equals(this.p, ne7Var.p);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.p) + ((Arrays.hashCode(this.o) + (((this.m.hashCode() * 31) + (this.n ? 1 : 0)) * 31)) * 31);
    }
}
