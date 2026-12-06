package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class iq5 {
    public final yp5 a;
    public final ArrayList b;
    public final int c;
    public final sc0 d;
    public final vn e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public iq5(yp5 yp5Var, ArrayList arrayList, int i, sc0 sc0Var, vn vnVar, int i2, int i3, int i4) {
        vnVar.getClass();
        this.a = yp5Var;
        this.b = arrayList;
        this.c = i;
        this.d = sc0Var;
        this.e = vnVar;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static iq5 a(iq5 iq5Var, int i, sc0 sc0Var, vn vnVar, int i2) {
        if ((i2 & 1) != 0) {
            i = iq5Var.c;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            sc0Var = iq5Var.d;
        }
        sc0 sc0Var2 = sc0Var;
        if ((i2 & 4) != 0) {
            vnVar = iq5Var.e;
        }
        vn vnVar2 = vnVar;
        int i4 = iq5Var.f;
        int i5 = iq5Var.g;
        int i6 = iq5Var.h;
        vnVar2.getClass();
        return new iq5(iq5Var.a, iq5Var.b, i3, sc0Var2, vnVar2, i4, i5, i6);
    }

    public final rw5 b(vn vnVar) {
        vnVar.getClass();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = this.c;
        if (i >= size) {
            ed0.l("Check failed.");
            return null;
        }
        this.i++;
        sc0 sc0Var = this.d;
        if (sc0Var != null) {
            sw1 sw1Var = (sw1) sc0Var.n;
            zz2 zz2Var = (zz2) vnVar.b;
            sw1Var.getClass();
            zz2Var.getClass();
            zz2 zz2Var2 = sw1Var.b.h;
            if (zz2Var.e != zz2Var2.e || !ua3.m(zz2Var.d, zz2Var2.d)) {
                lo0.l(arrayList.get(i - 1), " must retain the same host and port", "network interceptor ");
                return null;
            }
            if (this.i != 1) {
                lo0.l(arrayList.get(i - 1), " must call proceed() exactly once", "network interceptor ");
                return null;
            }
        }
        int i2 = i + 1;
        iq5 iq5VarA = a(this, i2, null, vnVar, 58);
        t83 t83Var = (t83) arrayList.get(i);
        rw5 rw5VarA = t83Var.a(iq5VarA);
        if (rw5VarA == null) {
            throw new NullPointerException("interceptor " + t83Var + " returned null");
        }
        if (sc0Var != null && i2 < arrayList.size() && iq5VarA.i != 1) {
            lo0.l(t83Var, " must call proceed() exactly once", "network interceptor ");
            return null;
        }
        if (rw5VarA.r != null) {
            return rw5VarA;
        }
        lo0.l(t83Var, " returned a response with no body", "interceptor ");
        return null;
    }
}
