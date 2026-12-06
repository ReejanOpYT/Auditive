package defpackage;

import android.text.SegmentFinder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class om extends SegmentFinder {
    public final /* synthetic */ bp7 a;

    public om(bp7 bp7Var) {
        this.a = bp7Var;
    }

    public final int nextEndBoundary(int i) {
        return this.a.r(i);
    }

    public final int nextStartBoundary(int i) {
        return this.a.i(i);
    }

    public final int previousEndBoundary(int i) {
        return this.a.j(i);
    }

    public final int previousStartBoundary(int i) {
        return this.a.p(i);
    }
}
