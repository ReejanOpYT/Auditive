package defpackage;

import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sa3 extends pa3 {
    public oa3 m;
    public boolean n;

    @Override // defpackage.pa3
    public final long j0(z14 z14Var, long j) {
        int iP = this.m == oa3.i ? z14Var.p(dw0.g(j)) : z14Var.r(dw0.g(j));
        if (iP < 0) {
            iP = 0;
        }
        if (iP < 0) {
            e43.a("width must be >= 0");
        }
        return fw0.h(iP, iP, 0, ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
    }

    @Override // defpackage.pa3
    public final boolean k0() {
        return this.n;
    }

    @Override // defpackage.pa3, defpackage.ci3
    public final int maxIntrinsicWidth(ma3 ma3Var, la3 la3Var, int i) {
        return this.m == oa3.i ? la3Var.p(i) : la3Var.r(i);
    }

    @Override // defpackage.pa3, defpackage.ci3
    public final int minIntrinsicWidth(ma3 ma3Var, la3 la3Var, int i) {
        return this.m == oa3.i ? la3Var.p(i) : la3Var.r(i);
    }
}
