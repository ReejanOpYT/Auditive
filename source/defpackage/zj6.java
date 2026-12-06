package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zj6 {
    public final dz5 a;
    public final dz5 b;
    public final dz5 c;
    public final dz5 d;
    public final dz5 e;
    public final dz5 f;
    public final dz5 g;
    public final dz5 h;

    public zj6(dz5 dz5Var, dz5 dz5Var2, dz5 dz5Var3, dz5 dz5Var4, dz5 dz5Var5) {
        dz5 dz5Var6 = nj6.e;
        dz5 dz5Var7 = nj6.g;
        dz5 dz5Var8 = nj6.h;
        this.a = dz5Var;
        this.b = dz5Var2;
        this.c = dz5Var3;
        this.d = dz5Var4;
        this.e = dz5Var5;
        this.f = dz5Var6;
        this.g = dz5Var7;
        this.h = dz5Var8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj6)) {
            return false;
        }
        zj6 zj6Var = (zj6) obj;
        return ua3.m(this.a, zj6Var.a) && ua3.m(this.b, zj6Var.b) && ua3.m(this.c, zj6Var.c) && ua3.m(this.d, zj6Var.d) && ua3.m(this.e, zj6Var.e) && ua3.m(this.f, zj6Var.f) && ua3.m(this.g, zj6Var.g) && ua3.m(this.h, zj6Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", largeIncreased=" + this.f + ", extraLarge=" + this.e + ", extralargeIncreased=" + this.g + ", extraExtraLarge=" + this.h + ')';
    }
}
