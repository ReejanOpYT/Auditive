package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pp4 implements Comparable {
    public final qp4 i;
    public final Bundle m;
    public final boolean n;
    public final int o;
    public final boolean p;

    public pp4(qp4 qp4Var, Bundle bundle, boolean z, int i, boolean z2) {
        this.i = qp4Var;
        this.m = bundle;
        this.n = z;
        this.o = i;
        this.p = z2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(pp4 pp4Var) {
        pp4Var.getClass();
        boolean z = pp4Var.p;
        boolean z2 = pp4Var.n;
        Bundle bundle = pp4Var.m;
        boolean z3 = this.n;
        if (z3 && !z2) {
            return 1;
        }
        if (!z3 && z2) {
            return -1;
        }
        int i = this.o - pp4Var.o;
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        Bundle bundle2 = this.m;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size();
            bundle.getClass();
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z4 = this.p;
        if (!z4 || z) {
            return (z4 || !z) ? 0 : -1;
        }
        return 1;
    }
}
