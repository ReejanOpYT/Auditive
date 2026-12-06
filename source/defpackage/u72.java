package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u72 implements r72 {
    public final /* synthetic */ byte i;
    public final Object m;

    public /* synthetic */ u72(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        j0 j0Var;
        i06 i06Var;
        Throwable th;
        au6 au6Var;
        byte b = this.i;
        Unit unit = Unit.a;
        Object obj = this.m;
        vz0 vz0Var = vz0.i;
        cy0 cy0Var2 = null;
        switch (b) {
            case 0:
                u uVar = new u(obj, (Object) s72Var, cy0Var2, (byte) 26);
                t72 t72Var = new t72(cy0Var, cy0Var.getContext());
                Object objO = mj6.o(t72Var, true, t72Var, uVar);
                return objO == vz0Var ? objO : unit;
            case 1:
                if (cy0Var instanceof j0) {
                    j0Var = (j0) cy0Var;
                    int i = j0Var.o;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        j0Var.o = i - Integer.MIN_VALUE;
                    } else {
                        j0Var = new j0(this, cy0Var);
                    }
                } else {
                    j0Var = new j0(this, cy0Var);
                }
                Object obj2 = j0Var.m;
                int i2 = j0Var.o;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i06Var = j0Var.i;
                    try {
                        mt.R(obj2);
                        i06Var.releaseIntercepted();
                        return unit;
                    } catch (Throwable th2) {
                        th = th2;
                        i06Var.releaseIntercepted();
                        throw th;
                    }
                }
                mt.R(obj2);
                i06 i06Var2 = new i06(s72Var, j0Var.getContext());
                try {
                    j0Var.i = i06Var2;
                    j0Var.o = 1;
                    Object objInvoke = ((gg2) obj).invoke(i06Var2, j0Var);
                    if (objInvoke != vz0Var) {
                        objInvoke = unit;
                    }
                    if (objInvoke == vz0Var) {
                        return vz0Var;
                    }
                    i06Var = i06Var2;
                    i06Var.releaseIntercepted();
                    return unit;
                } catch (Throwable th3) {
                    i06Var = i06Var2;
                    th = th3;
                    i06Var.releaseIntercepted();
                    throw th;
                }
            default:
                if (cy0Var instanceof au6) {
                    au6Var = (au6) cy0Var;
                    int i3 = au6Var.m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        au6Var.m = i3 - Integer.MIN_VALUE;
                    } else {
                        au6Var = new au6(this, cy0Var);
                    }
                } else {
                    au6Var = new au6(this, cy0Var);
                }
                Object obj3 = au6Var.i;
                int i4 = au6Var.m;
                if (i4 != 0) {
                    if (i4 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mt.R(obj3);
                    }
                    return null;
                }
                mt.R(obj3);
                j82 j82Var = new j82((byte) 13, s72Var, (Object) new vs5());
                au6Var.m = 1;
                if (((gu6) obj).collect(j82Var, au6Var) == vz0Var) {
                    return vz0Var;
                }
                lo0.n();
                return null;
        }
    }
}
