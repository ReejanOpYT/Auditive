package defpackage;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cw0 {
    public static final cw0 i;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int a = 1;
    public long f = -1;
    public long g = -1;
    public rx0 h = new rx0();

    static {
        rx0 rx0Var = new rx0();
        cw0 cw0Var = new cw0();
        cw0Var.a = 1;
        cw0Var.f = -1L;
        cw0Var.g = -1L;
        new HashSet();
        cw0Var.b = false;
        cw0Var.c = false;
        cw0Var.a = 1;
        cw0Var.d = false;
        cw0Var.e = false;
        cw0Var.h = rx0Var;
        cw0Var.f = -1L;
        cw0Var.g = -1L;
        i = cw0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cw0.class != obj.getClass()) {
            return false;
        }
        cw0 cw0Var = (cw0) obj;
        if (this.b == cw0Var.b && this.c == cw0Var.c && this.d == cw0Var.d && this.e == cw0Var.e && this.f == cw0Var.f && this.g == cw0Var.g && this.a == cw0Var.a) {
            return this.h.equals(cw0Var.h);
        }
        return false;
    }

    public final int hashCode() {
        int iC = ((((((((oj5.C(this.a) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iC + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return this.h.a.hashCode() + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }
}
