package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f87 {
    public final z31 a;
    public final ze1 b;

    public f87(z31 z31Var) {
        z31Var.getClass();
        this.a = z31Var;
        this.b = new ze1(jb1.K(z31Var.getData(), "ThemePreferences"), (byte) 8);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, dy0 dy0Var) {
        w77 w77Var;
        if (dy0Var instanceof w77) {
            w77Var = (w77) dy0Var;
            int i = w77Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                w77Var.n = i - Integer.MIN_VALUE;
            } else {
                w77Var = new w77(this, dy0Var);
            }
        } else {
            w77Var = new w77(this, dy0Var);
        }
        Object obj = w77Var.i;
        int i2 = w77Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            we1 we1Var = new we1(z, cy0Var, (byte) 28);
            w77Var.n = 1;
            Object objP = ob1.p(this.a, we1Var, w77Var);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, dy0 dy0Var) {
        x77 x77Var;
        if (dy0Var instanceof x77) {
            x77Var = (x77) dy0Var;
            int i = x77Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                x77Var.n = i - Integer.MIN_VALUE;
            } else {
                x77Var = new x77(this, dy0Var);
            }
        } else {
            x77Var = new x77(this, dy0Var);
        }
        Object obj = x77Var.i;
        int i2 = x77Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            we1 we1Var = new we1(z, cy0Var, (byte) 29);
            x77Var.n = 1;
            Object objP = ob1.p(this.a, we1Var, x77Var);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, String str2, dy0 dy0Var) {
        y77 y77Var;
        if (dy0Var instanceof y77) {
            y77Var = (y77) dy0Var;
            int i = y77Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                y77Var.n = i - Integer.MIN_VALUE;
            } else {
                y77Var = new y77(this, dy0Var);
            }
        } else {
            y77Var = new y77(this, dy0Var);
        }
        Object obj = y77Var.i;
        int i2 = y77Var.n;
        byte b = 1;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            ob6 ob6Var = new ob6(str, str2, cy0Var, b);
            y77Var.n = 1;
            Object objP = ob1.p(this.a, ob6Var, y77Var);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(boolean z, dy0 dy0Var) {
        z77 z77Var;
        if (dy0Var instanceof z77) {
            z77Var = (z77) dy0Var;
            int i = z77Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                z77Var.n = i - Integer.MIN_VALUE;
            } else {
                z77Var = new z77(this, dy0Var);
            }
        } else {
            z77Var = new z77(this, dy0Var);
        }
        Object obj = z77Var.i;
        int i2 = z77Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            a87 a87Var = new a87(z, cy0Var, (byte) 0);
            z77Var.n = 1;
            Object objP = ob1.p(this.a, a87Var, z77Var);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(e3 e3Var, dy0 dy0Var) {
        b87 b87Var;
        if (dy0Var instanceof b87) {
            b87Var = (b87) dy0Var;
            int i = b87Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                b87Var.n = i - Integer.MIN_VALUE;
            } else {
                b87Var = new b87(this, dy0Var);
            }
        } else {
            b87Var = new b87(this, dy0Var);
        }
        Object obj = b87Var.i;
        int i2 = b87Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            td6 td6Var = new td6(e3Var, cy0Var, (byte) 5);
            b87Var.n = 1;
            Object objP = ob1.p(this.a, td6Var, b87Var);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(u77 u77Var, dy0 dy0Var) {
        c87 c87Var;
        if (dy0Var instanceof c87) {
            c87Var = (c87) dy0Var;
            int i = c87Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c87Var.n = i - Integer.MIN_VALUE;
            } else {
                c87Var = new c87(this, dy0Var);
            }
        } else {
            c87Var = new c87(this, dy0Var);
        }
        Object obj = c87Var.i;
        int i2 = c87Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            td6 td6Var = new td6(u77Var, cy0Var, (byte) 6);
            c87Var.n = 1;
            Object objP = ob1.p(this.a, td6Var, c87Var);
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
