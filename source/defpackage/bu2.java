package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bu2 implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ku2 m;

    public /* synthetic */ bu2(ku2 ku2Var, byte b) {
        this.i = b;
        this.m = ku2Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(cy0 cy0Var) {
        cu2 cu2Var;
        if (cy0Var instanceof cu2) {
            cu2Var = (cu2) cy0Var;
            int i = cu2Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                cu2Var.n = i - Integer.MIN_VALUE;
            } else {
                cu2Var = new cu2(this, cy0Var);
            }
        } else {
            cu2Var = new cu2(this, cy0Var);
        }
        Object obj = cu2Var.i;
        int i2 = cu2Var.n;
        if (i2 == 0) {
            mt.R(obj);
            cu2Var.n = 1;
            Object objR = jb1.r(1200L, cu2Var);
            vz0 vz0Var = vz0.i;
            if (objR == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        this.m.l();
        return Unit.a;
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        Object value;
        switch (this.i) {
            case 0:
                ec4 ec4Var = (ec4) obj;
                iu6 iu6Var = this.m.j;
                do {
                    value = iu6Var.getValue();
                } while (!iu6Var.c(value, vt2.a((vt2) value, false, false, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, false, ec4Var.c, false, 3145727)));
                return Unit.a;
            default:
                return a(cy0Var);
        }
    }
}
