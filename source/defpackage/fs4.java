package defpackage;

import androidx.work.impl.model.WorkSpec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fs4 extends yv0 {
    static {
        pt3.g("NetworkNotRoamingCtrlr");
    }

    @Override // defpackage.yv0
    public final boolean a(WorkSpec workSpec) {
        return workSpec.constraints.a == 4;
    }

    @Override // defpackage.yv0
    public final boolean b(Object obj) {
        hs4 hs4Var = (hs4) obj;
        return (hs4Var.a && hs4Var.d) ? false : true;
    }
}
