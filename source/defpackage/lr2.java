package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lr2 extends qr2 {
    public final int d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final sp1 q;
    public final m23 r;
    public final m23 s;
    public final wt5 t;
    public final long u;
    public final kr2 v;

    public lr2(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, sp1 sp1Var, List list2, List list3, kr2 kr2Var, Map map) {
        long j6;
        super(str, list, z3);
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = sp1Var;
        this.r = m23.k(list2);
        this.s = m23.k(list3);
        this.t = wt5.a(map);
        if (!list3.isEmpty()) {
            gr2 gr2Var = (gr2) pd1.J(list3);
            j6 = gr2Var.p + gr2Var.n;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            ir2 ir2Var = (ir2) pd1.J(list2);
            j6 = ir2Var.p + ir2Var.n;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = kr2Var;
    }

    @Override // defpackage.g62
    public final Object a(List list) {
        return this;
    }
}
