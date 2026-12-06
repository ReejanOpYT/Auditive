package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class md1 implements vm3 {
    public final /* synthetic */ boolean i;
    public final /* synthetic */ List m;
    public final /* synthetic */ ep4 n;

    public md1(ep4 ep4Var, List list, boolean z) {
        this.i = z;
        this.m = list;
        this.n = ep4Var;
    }

    @Override // defpackage.vm3
    public final void h(ym3 ym3Var, om3 om3Var) {
        boolean z = this.i;
        ep4 ep4Var = this.n;
        List list = this.m;
        if (z && !list.contains(ep4Var)) {
            list.add(ep4Var);
        }
        if (om3Var == om3.ON_START && !list.contains(ep4Var)) {
            list.add(ep4Var);
        }
        if (om3Var == om3.ON_STOP) {
            list.remove(ep4Var);
        }
    }
}
