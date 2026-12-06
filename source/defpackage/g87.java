package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g87 {
    public final u77 a;
    public final String b;
    public final String c;
    public final e3 d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public g87(u77 u77Var, String str, String str2, e3 e3Var, boolean z, boolean z2, boolean z3) {
        this.a = u77Var;
        this.b = str;
        this.c = str2;
        this.d = e3Var;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g87)) {
            return false;
        }
        g87 g87Var = (g87) obj;
        return this.a == g87Var.a && this.b.equals(g87Var.b) && this.c.equals(g87Var.c) && this.d == g87Var.d && this.e == g87Var.e && this.f == g87Var.f && this.g == g87Var.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + gn4.e(gn4.e((this.d.hashCode() + gn4.d(gn4.d(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThemePrefs(themeMode=");
        sb.append(this.a);
        sb.append(", accentColor=");
        sb.append(this.b);
        sb.append(", accentLight=");
        sb.append(this.c);
        sb.append(", accentMode=");
        sb.append(this.d);
        sb.append(", amoled=");
        gn4.B(sb, this.e, ", liquidGlass=", this.f, ", md3NavBar=");
        return oj5.m(")", this.g, sb);
    }
}
