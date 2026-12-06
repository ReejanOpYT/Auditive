package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x44 implements n90 {
    public static final x44 q = new x44(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final gc2 w;
    public final long i;
    public final long m;
    public final long n;
    public final float o;
    public final float p;

    static {
        int i = nl7.a;
        r = Integer.toString(0, 36);
        s = Integer.toString(1, 36);
        t = Integer.toString(2, 36);
        u = Integer.toString(3, 36);
        v = Integer.toString(4, 36);
        w = new gc2((byte) 27);
    }

    public x44(long j, long j2, long j3, float f, float f2) {
        this.i = j;
        this.m = j2;
        this.n = j3;
        this.o = f;
        this.p = f2;
    }

    public final w44 a() {
        w44 w44Var = new w44();
        w44Var.a = this.i;
        w44Var.b = this.m;
        w44Var.c = this.n;
        w44Var.d = this.o;
        w44Var.e = this.p;
        return w44Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x44)) {
            return false;
        }
        x44 x44Var = (x44) obj;
        return this.i == x44Var.i && this.m == x44Var.m && this.n == x44Var.n && this.o == x44Var.o && this.p == x44Var.p;
    }

    public final int hashCode() {
        long j = this.i;
        long j2 = this.m;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.n;
        int i2 = (i + ((int) ((j3 >>> 32) ^ j3))) * 31;
        float f = this.o;
        int iFloatToIntBits = (i2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.p;
        return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }
}
