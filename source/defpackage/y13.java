package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y13 {
    public static int k;
    public static final b98 l = new b98(18);
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final sm7 f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public y13(String str, float f, float f2, float f3, float f4, sm7 sm7Var, long j, int i, boolean z) {
        int i2;
        synchronized (l) {
            i2 = k;
            k = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = sm7Var;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y13)) {
            return false;
        }
        y13 y13Var = (y13) obj;
        if (!ua3.m(this.a, y13Var.a) || !hm1.b(this.b, y13Var.b) || !hm1.b(this.c, y13Var.c) || this.d != y13Var.d || this.e != y13Var.e || !this.f.equals(y13Var.f)) {
            return false;
        }
        long j = y13Var.g;
        int i = vn0.h;
        return hi7.a(this.g, j) && this.h == y13Var.h && this.i == y13Var.i;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + g21.b(this.e, g21.b(this.d, g21.b(this.c, g21.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = vn0.h;
        return Boolean.hashCode(this.i) + g21.c(this.h, gn4.c(iHashCode, 31, this.g), 31);
    }
}
