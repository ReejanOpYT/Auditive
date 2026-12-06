package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ra1 extends ta1 implements Comparable {
    public final int p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final boolean x;

    public ra1(int i, pd7 pd7Var, int i2, na1 na1Var, int i3, String str) {
        int iBitCount;
        int iB;
        super(i, pd7Var, i2);
        int i4 = 0;
        this.q = va1.d(i3, false);
        int i5 = this.o.o;
        int i6 = na1Var.G;
        m23 m23Var = na1Var.E;
        int i7 = i5 & (~i6);
        this.r = (i7 & 1) != 0;
        this.s = (i7 & 2) != 0;
        m23 m23VarP = m23Var.isEmpty() ? m23.p(VideoStream.RESOLUTION_UNKNOWN) : m23Var;
        int i8 = 0;
        while (true) {
            int size = m23VarP.size();
            iBitCount = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
            if (i8 >= size) {
                iB = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iB = va1.b(this.o, (String) m23VarP.get(i8), na1Var.H);
                if (iB > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.t = i8;
        this.u = iB;
        int i9 = this.o.p;
        int i10 = na1Var.F;
        iBitCount = (i9 == 0 || i9 != i10) ? Integer.bitCount(i9 & i10) : iBitCount;
        this.v = iBitCount;
        this.x = (this.o.p & 1088) != 0;
        int iB2 = va1.b(this.o, str, va1.f(str) == null);
        this.w = iB2;
        boolean z = iB > 0 || (m23Var.isEmpty() && iBitCount > 0) || this.r || (this.s && iB2 > 0);
        if (va1.d(i3, na1Var.X) && z) {
            i4 = 1;
        }
        this.p = i4;
    }

    @Override // defpackage.ta1
    public final int a() {
        return this.p;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ra1 ra1Var) {
        sp0 sp0VarC = sp0.a.c(this.q, ra1Var.q);
        Integer numValueOf = Integer.valueOf(this.t);
        Integer numValueOf2 = Integer.valueOf(ra1Var.t);
        bp4 bp4Var = bp4.m;
        bp4 bp4Var2 = bp4.n;
        sp0 sp0VarB = sp0VarC.b(numValueOf, numValueOf2, bp4Var2);
        int i = ra1Var.u;
        int i2 = this.u;
        sp0 sp0VarA = sp0VarB.a(i2, i);
        int i3 = ra1Var.v;
        int i4 = this.v;
        sp0 sp0VarC2 = sp0VarA.a(i4, i3).c(this.r, ra1Var.r);
        Boolean boolValueOf = Boolean.valueOf(this.s);
        Boolean boolValueOf2 = Boolean.valueOf(ra1Var.s);
        if (i2 != 0) {
            bp4Var = bp4Var2;
        }
        sp0 sp0VarA2 = sp0VarC2.b(boolValueOf, boolValueOf2, bp4Var).a(this.w, ra1Var.w);
        if (i4 == 0) {
            sp0VarA2 = sp0VarA2.d(this.x, ra1Var.x);
        }
        return sp0VarA2.e();
    }
}
