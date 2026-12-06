package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h34 extends ik0 {
    public final long u;

    public h34(u31 u31Var, y31 y31Var, pc2 pc2Var, int i, Object obj, long j, long j2, long j3) {
        super(u31Var, y31Var, 1, pc2Var, i, obj, j, j2);
        pc2Var.getClass();
        this.u = j3;
    }

    public long a() {
        long j = this.u;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public boolean b() {
        throw null;
    }
}
