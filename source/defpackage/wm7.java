package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wm7 extends um7 {
    public final String i;
    public final List m;
    public final int n;
    public final p80 o;
    public final float p;
    public final p80 q;
    public final float r;
    public final float s;
    public final int t;
    public final int u;
    public final float v;
    public final float w;
    public final float x;
    public final float y;

    public wm7(String str, List list, int i, p80 p80Var, float f, p80 p80Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.i = str;
        this.m = list;
        this.n = i;
        this.o = p80Var;
        this.p = f;
        this.q = p80Var2;
        this.r = f2;
        this.s = f3;
        this.t = i2;
        this.u = i3;
        this.v = f4;
        this.w = f5;
        this.x = f6;
        this.y = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wm7.class != obj.getClass()) {
            return false;
        }
        wm7 wm7Var = (wm7) obj;
        return this.i.equals(wm7Var.i) && ua3.m(this.o, wm7Var.o) && this.p == wm7Var.p && ua3.m(this.q, wm7Var.q) && this.r == wm7Var.r && this.s == wm7Var.s && this.t == wm7Var.t && this.u == wm7Var.u && this.v == wm7Var.v && this.w == wm7Var.w && this.x == wm7Var.x && this.y == wm7Var.y && this.n == wm7Var.n && ua3.m(this.m, wm7Var.m);
    }

    public final int hashCode() {
        int iF = gn4.f(this.i.hashCode() * 31, this.m, 31);
        p80 p80Var = this.o;
        int iB = g21.b(this.p, (iF + (p80Var != null ? p80Var.hashCode() : 0)) * 31, 31);
        p80 p80Var2 = this.q;
        return Integer.hashCode(this.n) + g21.b(this.y, g21.b(this.x, g21.b(this.w, g21.b(this.v, g21.c(this.u, g21.c(this.t, g21.b(this.s, g21.b(this.r, (iB + (p80Var2 != null ? p80Var2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
