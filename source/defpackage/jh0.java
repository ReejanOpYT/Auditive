package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jh0 extends fx6 implements Comparable {
    public long w;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        jh0 jh0Var = (jh0) obj;
        if (e(4) != jh0Var.e(4)) {
            return e(4) ? 1 : -1;
        }
        long j = this.r - jh0Var.r;
        if (j == 0) {
            j = this.w - jh0Var.w;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
