package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rw4 extends kw4 implements kp5 {
    /* JADX WARN: Code duplicated, block: B:68:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Object obj, dy0 dy0Var) throws Throwable {
        qw4 qw4Var;
        le3 le3Var;
        Throwable th;
        tp5 tp5Var;
        le3 le3Var2;
        Unit unit;
        Throwable th2;
        Unit unit2;
        if (dy0Var instanceof qw4) {
            qw4Var = (qw4) dy0Var;
            int i = qw4Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                qw4Var.q = i - Integer.MIN_VALUE;
            } else {
                qw4Var = new qw4(this, dy0Var);
            }
        } else {
            qw4Var = new qw4(this, dy0Var);
        }
        Object obj2 = qw4Var.o;
        int i2 = qw4Var.q;
        Unit unit3 = Unit.a;
        Throwable th3 = null;
        if (i2 == 0) {
            mt.R(obj2);
            if (this.c.a.get()) {
                ed0.l("This scope has already been closed.");
                return null;
            }
            l45 l45Var = this.b;
            l45Var.getClass();
            le3 le3VarL = this.a.l(l45Var);
            try {
                tp5 tp5Var2 = new tp5(le3.c(le3VarL));
                try {
                    qw4Var.i = le3VarL;
                    qw4Var.m = le3VarL;
                    qw4Var.n = tp5Var2;
                    qw4Var.q = 1;
                    nn2.k(obj, tp5Var2);
                    vz0 vz0Var = vz0.i;
                    if (unit3 == vz0Var) {
                        return vz0Var;
                    }
                    le3Var2 = le3VarL;
                    le3Var = le3Var2;
                    tp5Var = tp5Var2;
                } catch (Throwable th4) {
                    th = th4;
                    le3Var = le3VarL;
                    tp5Var = tp5Var2;
                    if (tp5Var != null) {
                        tp5Var.close();
                    }
                    th2 = th;
                    unit2 = null;
                }
            } catch (Throwable th5) {
                le3Var = le3VarL;
                th = th5;
                if (le3Var != null) {
                    le3Var.close();
                }
                th3 = th;
                unit = null;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tp5Var = qw4Var.n;
            le3Var2 = qw4Var.m;
            le3Var = qw4Var.i;
            try {
                mt.R(obj2);
            } catch (Throwable th6) {
                th = th6;
                if (tp5Var != null) {
                    try {
                        try {
                            tp5Var.close();
                        } catch (Throwable th7) {
                            bc1.f(th, th7);
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        if (le3Var != null) {
                            try {
                                le3Var.close();
                            } catch (Throwable th9) {
                                bc1.f(th, th9);
                            }
                        }
                        th3 = th;
                        unit = null;
                    }
                }
                th2 = th;
                unit2 = null;
            }
        }
        le3Var2.flush();
        if (tp5Var != null) {
            try {
                tp5Var.close();
            } catch (Throwable th10) {
                th2 = th10;
            }
        }
        th2 = null;
        unit2 = unit3;
        if (th2 != null) {
            throw th2;
        }
        unit2.getClass();
        if (le3Var != null) {
            try {
                le3Var.close();
            } catch (Throwable th11) {
                th3 = th11;
            }
        }
        unit = unit3;
        if (th3 != null) {
            throw th3;
        }
        unit.getClass();
        return unit3;
    }
}
