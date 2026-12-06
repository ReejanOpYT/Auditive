package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g41 implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ zk5 m;

    public /* synthetic */ g41(zk5 zk5Var, byte b) {
        this.i = b;
        this.m = zk5Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        z72 z72Var;
        byte b = this.i;
        Unit unit = Unit.a;
        zk5 zk5Var = this.m;
        vz0 vz0Var = vz0.i;
        switch (b) {
            case 0:
                Object objI = zk5Var.p.i(cy0Var, obj);
                return objI == vz0Var ? objI : unit;
            default:
                if (cy0Var instanceof z72) {
                    z72Var = (z72) cy0Var;
                    int i = z72Var.n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        z72Var.n = i - Integer.MIN_VALUE;
                    } else {
                        z72Var = new z72(this, cy0Var);
                    }
                } else {
                    z72Var = new z72(this, cy0Var);
                }
                Object obj2 = z72Var.i;
                int i2 = z72Var.n;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mt.R(obj2);
                        return unit;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj2);
                if (obj == null) {
                    obj = fu4.l0;
                }
                z72Var.n = 1;
                return zk5Var.p.i(z72Var, obj) == vz0Var ? vz0Var : unit;
        }
    }
}
