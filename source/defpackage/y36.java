package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y36 {
    public final z31 a;
    public final ze1 b;

    public y36(z31 z31Var) {
        z31Var.getClass();
        this.a = z31Var;
        this.b = new ze1(jb1.K(z31Var.getData(), "ScrobblerPreferences"), (byte) 5);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, dy0 dy0Var) {
        v36 v36Var;
        if (dy0Var instanceof v36) {
            v36Var = (v36) dy0Var;
            int i = v36Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                v36Var.n = i - Integer.MIN_VALUE;
            } else {
                v36Var = new v36(this, dy0Var);
            }
        } else {
            v36Var = new v36(this, dy0Var);
        }
        Object obj = v36Var.i;
        int i2 = v36Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            we1 we1Var = new we1(z, cy0Var, (byte) 6);
            v36Var.n = 1;
            Object objP = ob1.p(this.a, we1Var, v36Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }
}
