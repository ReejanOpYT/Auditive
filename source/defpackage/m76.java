package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m76 extends l76 {
    public final List j;

    public m76(wo5 wo5Var, long j, long j2, long j3, long j4, List list, long j5, List list2, long j6, long j7) {
        super(wo5Var, j, j2, j3, j4, list, j5, j6, j7);
        this.j = list2;
    }

    @Override // defpackage.l76
    public final long d(long j) {
        return this.j.size();
    }

    @Override // defpackage.l76
    public final wo5 h(iv5 iv5Var, long j) {
        return (wo5) this.j.get((int) (j - this.d));
    }

    @Override // defpackage.l76
    public final boolean i() {
        return true;
    }
}
