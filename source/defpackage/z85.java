package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z85 implements n90 {
    public final Object i;
    public final int m;
    public final e54 n;
    public final Object o;
    public final int p;
    public final long q;
    public final long r;
    public final int s;
    public final int t;

    static {
        int i = nl7.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public z85(Object obj, int i, e54 e54Var, Object obj2, int i2, long j, long j2, int i3, int i4) {
        this.i = obj;
        this.m = i;
        this.n = e54Var;
        this.o = obj2;
        this.p = i2;
        this.q = j;
        this.r = j2;
        this.s = i3;
        this.t = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z85.class == obj.getClass()) {
            z85 z85Var = (z85) obj;
            if (this.m == z85Var.m && this.p == z85Var.p && this.q == z85Var.q && this.r == z85Var.r && this.s == z85Var.s && this.t == z85Var.t && be1.T(this.n, z85Var.n) && be1.T(this.i, z85Var.i) && be1.T(this.o, z85Var.o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.i, Integer.valueOf(this.m), this.n, this.o, Integer.valueOf(this.p), Long.valueOf(this.q), Long.valueOf(this.r), Integer.valueOf(this.s), Integer.valueOf(this.t)});
    }
}
