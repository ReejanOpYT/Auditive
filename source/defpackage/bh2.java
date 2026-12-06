package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bh2 extends ot0 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final km4 e;
    public final r35 f;
    public final /* synthetic */ dh2 g;

    public bh2(dh2 dh2Var, long j, boolean z, boolean z2, az5 az5Var) {
        this.g = dh2Var;
        this.a = j;
        this.b = z;
        this.c = z2;
        km4 km4Var = q26.a;
        this.e = new km4();
        this.f = new r35(y55.o, fc8.A);
    }

    @Override // defpackage.ot0
    public final void a(tt0 tt0Var, gg2 gg2Var) {
        this.g.b.a(tt0Var, gg2Var);
    }

    @Override // defpackage.ot0
    public final km4 b(tt0 tt0Var, hl6 hl6Var, gg2 gg2Var) {
        return this.g.b.b(tt0Var, hl6Var, gg2Var);
    }

    @Override // defpackage.ot0
    public final void c() {
        this.g.A--;
    }

    @Override // defpackage.ot0
    public final boolean d() {
        return this.g.b.d();
    }

    @Override // defpackage.ot0
    public final boolean e() {
        return this.b;
    }

    @Override // defpackage.ot0
    public final boolean f() {
        return this.c;
    }

    @Override // defpackage.ot0
    public final long g() {
        return this.a;
    }

    @Override // defpackage.ot0
    public final nt0 h() {
        return this.g.h;
    }

    @Override // defpackage.ot0
    public final y55 i() {
        return (y55) this.f.getValue();
    }

    @Override // defpackage.ot0
    public final lz0 j() {
        return this.g.b.j();
    }

    @Override // defpackage.ot0
    public final boolean k() {
        return this.g.b.k();
    }

    @Override // defpackage.ot0
    public final void l(tt0 tt0Var) {
        dh2 dh2Var = this.g;
        ot0 ot0Var = dh2Var.b;
        ot0Var.l(dh2Var.h);
        ot0Var.l(tt0Var);
    }

    @Override // defpackage.ot0
    public final ig4 m(jg4 jg4Var) {
        return this.g.b.m(jg4Var);
    }

    @Override // defpackage.ot0
    public final km4 n(tt0 tt0Var, hl6 hl6Var, km4 km4Var) {
        return this.g.b.n(tt0Var, hl6Var, km4Var);
    }

    @Override // defpackage.ot0
    public final void o(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.ot0
    public final void p(dh2 dh2Var) {
        this.e.a(dh2Var);
    }

    @Override // defpackage.ot0
    public final void q(jr5 jr5Var) {
        this.g.b.q(jr5Var);
    }

    @Override // defpackage.ot0
    public final void r(tt0 tt0Var) {
        this.g.b.r(tt0Var);
    }

    @Override // defpackage.ot0
    public final ne0 s(pi3 pi3Var) {
        return this.g.b.s(pi3Var);
    }

    @Override // defpackage.ot0
    public final void t() {
        this.g.A++;
    }

    @Override // defpackage.ot0
    public final void u(dh2 dh2Var) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                dh2Var.getClass();
                set.remove(dh2Var.y());
            }
        }
        if (dh2Var != null) {
            this.e.l(dh2Var);
        }
    }

    @Override // defpackage.ot0
    public final void v(tt0 tt0Var) {
        this.g.b.v(tt0Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    public final void w() {
        km4 km4Var = this.e;
        if (km4Var.h()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                Object[] objArr = km4Var.b;
                long[] jArr = km4Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    dh2 dh2Var = (dh2) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(dh2Var.y());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            km4Var.b();
        }
    }
}
