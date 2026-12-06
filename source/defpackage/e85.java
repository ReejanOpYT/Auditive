package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e85 {
    public static final gr1 a = new gr1(new xr3((byte) 25), (byte) 1);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(cm3 cm3Var, c6 c6Var, dy0 dy0Var) {
        c85 c85Var;
        if (dy0Var instanceof c85) {
            c85Var = (c85) dy0Var;
            int i = c85Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                c85Var.m = i - Integer.MIN_VALUE;
            } else {
                c85Var = new c85(dy0Var);
            }
        } else {
            c85Var = new c85(dy0Var);
        }
        Object obj = c85Var.i;
        int i2 = c85Var.m;
        if (i2 != 0) {
            if (i2 == 1) {
                throw oj5.b(obj);
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return;
        }
        mt.R(obj);
        if (!cm3Var.getNode().isAttached()) {
            ed0.j("establishTextInputSession called from an unattached node");
            return;
        }
        r05 r05VarK = nb1.K(cm3Var);
        y55 y55Var = (y55) nb1.J(cm3Var).M;
        y55Var.getClass();
        if (l5.O(y55Var, a) != null) {
            cr4.a();
        } else {
            c85Var.m = 1;
            b(r05VarK, c6Var, c85Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void b(r05 r05Var, gg2 gg2Var, dy0 dy0Var) {
        d85 d85Var;
        if (dy0Var instanceof d85) {
            d85Var = (d85) dy0Var;
            int i = d85Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                d85Var.m = i - Integer.MIN_VALUE;
            } else {
                d85Var = new d85(dy0Var);
            }
        } else {
            d85Var = new d85(dy0Var);
        }
        Object obj = d85Var.i;
        int i2 = d85Var.m;
        if (i2 == 0) {
            mt.R(obj);
            d85Var.m = 1;
            ((ae) r05Var).M(gg2Var, d85Var);
        } else {
            if (i2 == 1) {
                throw oj5.b(obj);
            }
            if (i2 == 2) {
                throw oj5.b(obj);
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
