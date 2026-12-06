package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class af1 {
    public final z31 a;
    public final ze1 b;

    public af1(z31 z31Var) {
        z31Var.getClass();
        this.a = z31Var;
        this.b = new ze1(jb1.K(z31Var.getData(), "DiscordPresencePreferences"), (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, dy0 dy0Var) {
        ve1 ve1Var;
        if (dy0Var instanceof ve1) {
            ve1Var = (ve1) dy0Var;
            int i = ve1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ve1Var.n = i - Integer.MIN_VALUE;
            } else {
                ve1Var = new ve1(this, dy0Var);
            }
        } else {
            ve1Var = new ve1(this, dy0Var);
        }
        Object obj = ve1Var.i;
        int i2 = ve1Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            we1 we1Var = new we1(z, cy0Var, (byte) 0);
            ve1Var.n = 1;
            Object objP = ob1.p(this.a, we1Var, ve1Var);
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
