package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eb6 implements bb6 {
    public final cn4 a = new cn4();
    public final db6 b = new db6(this);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(gg2 gg2Var, dy0 dy0Var) throws Throwable {
        cb6 cb6Var;
        cn4 cn4Var;
        gg2 gg2Var2;
        an4 an4Var;
        if (dy0Var instanceof cb6) {
            cb6Var = (cb6) dy0Var;
            int i = cb6Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                cb6Var.q = i - Integer.MIN_VALUE;
            } else {
                cb6Var = new cb6(this, dy0Var);
            }
        } else {
            cb6Var = new cb6(this, dy0Var);
        }
        Object obj = cb6Var.o;
        int i2 = cb6Var.q;
        Object obj2 = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(obj);
                cb6Var.i = this;
                cb6Var.m = (uy6) gg2Var;
                cn4Var = this.a;
                cb6Var.n = cn4Var;
                cb6Var.q = 1;
                gg2Var2 = gg2Var;
                if (cn4Var.c(cb6Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                an4Var = (an4) cb6Var.i;
                try {
                    mt.R(obj);
                    an4Var.e(null);
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    an4Var.e(null);
                    throw th;
                }
            }
            cn4 cn4Var2 = cb6Var.n;
            gg2 gg2Var3 = (gg2) cb6Var.m;
            eb6 eb6Var = (eb6) cb6Var.i;
            mt.R(obj);
            cn4Var = cn4Var2;
            this = eb6Var;
            gg2Var2 = gg2Var3;
            Object obj3 = this.b;
            cb6Var.i = cn4Var;
            cb6Var.m = null;
            cb6Var.n = null;
            cb6Var.q = 2;
            Object objInvoke = gg2Var2.invoke(obj3, cb6Var);
            if (objInvoke != obj2) {
                cn4 cn4Var3 = cn4Var;
                obj = objInvoke;
                an4Var = cn4Var3;
                an4Var.e(null);
                return obj;
            }
            return obj2;
        } catch (Throwable th2) {
            th = th2;
            an4Var = cn4Var;
            an4Var.e(null);
            throw th;
        }
    }
}
