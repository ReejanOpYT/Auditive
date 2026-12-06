package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sm7 extends um7 implements Iterable, se3 {
    public final String i;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final float q;
    public final float r;
    public final float s;
    public final List t;
    public final ArrayList u;

    public sm7(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.i = str;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = f5;
        this.r = f6;
        this.s = f7;
        this.t = list;
        this.u = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof sm7)) {
            return false;
        }
        sm7 sm7Var = (sm7) obj;
        return ua3.m(this.i, sm7Var.i) && this.m == sm7Var.m && this.n == sm7Var.n && this.o == sm7Var.o && this.p == sm7Var.p && this.q == sm7Var.q && this.r == sm7Var.r && this.s == sm7Var.s && ua3.m(this.t, sm7Var.t) && this.u.equals(sm7Var.u);
    }

    public final int hashCode() {
        return this.u.hashCode() + gn4.f(g21.b(this.s, g21.b(this.r, g21.b(this.q, g21.b(this.p, g21.b(this.o, g21.b(this.n, g21.b(this.m, this.i.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), this.t, 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e65(this);
    }
}
