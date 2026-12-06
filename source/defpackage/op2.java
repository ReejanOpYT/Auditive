package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class op2 {
    public static final zb0 d;
    public static final zb0 e;
    public static final zb0 f;
    public static final zb0 g;
    public static final zb0 h;
    public static final zb0 i;
    public final zb0 a;
    public final zb0 b;
    public final int c;

    static {
        zb0 zb0Var = zb0.o;
        d = h98.r(":");
        e = h98.r(":status");
        f = h98.r(":method");
        g = h98.r(":path");
        h = h98.r(":scheme");
        i = h98.r(":authority");
    }

    public op2(zb0 zb0Var, zb0 zb0Var2) {
        zb0Var.getClass();
        zb0Var2.getClass();
        this.a = zb0Var;
        this.b = zb0Var2;
        this.c = zb0Var2.d() + zb0Var.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof op2)) {
            return false;
        }
        op2 op2Var = (op2) obj;
        return ua3.m(this.a, op2Var.a) && ua3.m(this.b, op2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.q() + ": " + this.b.q();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public op2(String str, String str2) {
        this(h98.r(str), h98.r(str2));
        str.getClass();
        str2.getClass();
        zb0 zb0Var = zb0.o;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public op2(zb0 zb0Var, String str) {
        this(zb0Var, h98.r(str));
        zb0Var.getClass();
        str.getClass();
        zb0 zb0Var2 = zb0.o;
    }
}
