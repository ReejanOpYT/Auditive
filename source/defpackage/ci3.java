package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface ci3 extends mb1 {
    default int maxIntrinsicHeight(ma3 ma3Var, la3 la3Var, int i) {
        return mo20measure3p2s80s(new bb3(ma3Var, ma3Var.getLayoutDirection()), new d81(la3Var, nt4.m, ot4.m, (byte) 2), fw0.b(0, i, 0, 0, 13)).c();
    }

    default int maxIntrinsicWidth(ma3 ma3Var, la3 la3Var, int i) {
        return mo20measure3p2s80s(new bb3(ma3Var, ma3Var.getLayoutDirection()), new d81(la3Var, nt4.m, ot4.i, (byte) 2), fw0.b(0, 0, 0, i, 7)).e();
    }

    /* JADX INFO: renamed from: measure-3p2s80s */
    e24 mo20measure3p2s80s(f24 f24Var, z14 z14Var, long j);

    default int minIntrinsicHeight(ma3 ma3Var, la3 la3Var, int i) {
        return mo20measure3p2s80s(new bb3(ma3Var, ma3Var.getLayoutDirection()), new d81(la3Var, nt4.i, ot4.m, (byte) 2), fw0.b(0, i, 0, 0, 13)).c();
    }

    default int minIntrinsicWidth(ma3 ma3Var, la3 la3Var, int i) {
        return mo20measure3p2s80s(new bb3(ma3Var, ma3Var.getLayoutDirection()), new d81(la3Var, nt4.i, ot4.i, (byte) 2), fw0.b(0, 0, 0, i, 7)).e();
    }
}
