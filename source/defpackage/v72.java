package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v72 implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ yk5 m;

    public /* synthetic */ v72(yk5 yk5Var, byte b) {
        this.i = b;
        this.m = yk5Var;
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        byte b = this.i;
        Unit unit = Unit.a;
        yk5 yk5Var = this.m;
        switch (b) {
            case 0:
                yk5Var.setValue(obj);
                break;
            case 1:
                yk5Var.setValue(obj);
                break;
            default:
                yk5Var.setValue(obj);
                break;
        }
        return unit;
    }
}
