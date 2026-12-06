package defpackage;

import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ka3 extends pa3 {
    public oa3 m;
    public boolean n;

    @Override // defpackage.pa3
    public final long j0(z14 z14Var, long j) {
        int iC0 = this.m == oa3.i ? z14Var.c0(dw0.h(j)) : z14Var.b(dw0.h(j));
        if (iC0 < 0) {
            iC0 = 0;
        }
        if (iC0 < 0) {
            e43.a("height must be >= 0");
        }
        return fw0.h(0, ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE, iC0, iC0);
    }

    @Override // defpackage.pa3
    public final boolean k0() {
        return this.n;
    }

    @Override // defpackage.pa3, defpackage.ci3
    public final int maxIntrinsicHeight(ma3 ma3Var, la3 la3Var, int i) {
        return this.m == oa3.i ? la3Var.c0(i) : la3Var.b(i);
    }

    @Override // defpackage.pa3, defpackage.ci3
    public final int minIntrinsicHeight(ma3 ma3Var, la3 la3Var, int i) {
        return this.m == oa3.i ? la3Var.c0(i) : la3Var.b(i);
    }
}
