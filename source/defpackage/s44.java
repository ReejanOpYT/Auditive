package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s44 implements n90 {
    public static final t44 q = new t44(new r44());
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final gc2 w;
    public final long i;
    public final long m;
    public final boolean n;
    public final boolean o;
    public final boolean p;

    static {
        int i = nl7.a;
        r = Integer.toString(0, 36);
        s = Integer.toString(1, 36);
        t = Integer.toString(2, 36);
        u = Integer.toString(3, 36);
        v = Integer.toString(4, 36);
        w = new gc2((byte) 25);
    }

    public s44(r44 r44Var) {
        this.i = r44Var.a;
        this.m = r44Var.b;
        this.n = r44Var.c;
        this.o = r44Var.d;
        this.p = r44Var.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s44)) {
            return false;
        }
        s44 s44Var = (s44) obj;
        return this.i == s44Var.i && this.m == s44Var.m && this.n == s44Var.n && this.o == s44Var.o && this.p == s44Var.p;
    }

    public final int hashCode() {
        long j = this.i;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.m;
        return ((((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + (this.p ? 1 : 0);
    }
}
