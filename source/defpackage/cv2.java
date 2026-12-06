package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cv2 extends le4 implements qh5 {
    public rl4 i;
    public wu2 m;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j0(dy0 dy0Var) throws Throwable {
        zu2 zu2Var;
        wu2 wu2Var;
        if (dy0Var instanceof zu2) {
            zu2Var = (zu2) dy0Var;
            int i = zu2Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                zu2Var.o = i - Integer.MIN_VALUE;
            } else {
                zu2Var = new zu2(this, dy0Var);
            }
        } else {
            zu2Var = new zu2(this, dy0Var);
        }
        Object obj = zu2Var.m;
        int i2 = zu2Var.o;
        if (i2 == 0) {
            mt.R(obj);
            if (this.m == null) {
                wu2 wu2Var2 = new wu2();
                rl4 rl4Var = this.i;
                zu2Var.i = wu2Var2;
                zu2Var.o = 1;
                Object objB = rl4Var.b(wu2Var2, zu2Var);
                vz0 vz0Var = vz0.i;
                if (objB == vz0Var) {
                    return vz0Var;
                }
                wu2Var = wu2Var2;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wu2Var = zu2Var.i;
        mt.R(obj);
        this.m = wu2Var;
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k0(dy0 dy0Var) throws Throwable {
        av2 av2Var;
        if (dy0Var instanceof av2) {
            av2Var = (av2) dy0Var;
            int i = av2Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                av2Var.n = i - Integer.MIN_VALUE;
            } else {
                av2Var = new av2(this, dy0Var);
            }
        } else {
            av2Var = new av2(this, dy0Var);
        }
        Object obj = av2Var.i;
        int i2 = av2Var.n;
        if (i2 == 0) {
            mt.R(obj);
            wu2 wu2Var = this.m;
            if (wu2Var != null) {
                xu2 xu2Var = new xu2(wu2Var);
                rl4 rl4Var = this.i;
                av2Var.n = 1;
                Object objB = rl4Var.b(xu2Var, av2Var);
                vz0 vz0Var = vz0.i;
                if (objB == vz0Var) {
                    return vz0Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(obj);
        this.m = null;
        return Unit.a;
    }

    public final void l0() {
        wu2 wu2Var = this.m;
        if (wu2Var != null) {
            this.i.c(new xu2(wu2Var));
            this.m = null;
        }
    }

    @Override // defpackage.le4
    public final void onDetach() {
        l0();
    }

    @Override // defpackage.qh5
    public final void p(gh5 gh5Var, hh5 hh5Var, long j) {
        if (hh5Var == hh5.m) {
            int i = gh5Var.f;
            cy0 cy0Var = null;
            if (i == 4) {
                ua3.Y(getCoroutineScope(), null, null, new bv2(this, cy0Var, (byte) 0), 3);
            } else if (i == 5) {
                ua3.Y(getCoroutineScope(), null, null, new bv2(this, cy0Var, (byte) 1), 3);
            }
        }
    }

    @Override // defpackage.qh5
    public final void w() {
        l0();
    }
}
