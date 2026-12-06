package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ea6 implements s72 {
    public final ca6 i;

    public ea6(zk5 zk5Var) {
        this.i = zk5Var;
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        Object objI = this.i.i(cy0Var, obj);
        return objI == vz0.i ? objI : Unit.a;
    }
}
