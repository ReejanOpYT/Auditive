package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class la1 implements Comparable {
    public final boolean i;
    public final boolean m;

    public la1(pc2 pc2Var, int i) {
        this.i = (pc2Var.o & 1) != 0;
        this.m = va1.d(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        la1 la1Var = (la1) obj;
        return sp0.a.c(this.m, la1Var.m).c(this.i, la1Var.i).e();
    }
}
