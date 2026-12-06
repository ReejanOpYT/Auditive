package defpackage;

import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class hc3 extends rc3 {
    public final boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc3(fc3 fc3Var) {
        super(true);
        boolean z = true;
        Z(fc3Var);
        Unsafe unsafe = ur.a;
        long j = rc3.i;
        nj0 nj0Var = (nj0) unsafe.getObjectVolatile(this, j);
        oj0 oj0Var = nj0Var instanceof oj0 ? (oj0) nj0Var : null;
        if (oj0Var == null) {
            z = false;
            break;
        }
        rc3 rc3VarL = oj0Var.l();
        while (!rc3VarL.O()) {
            nj0 nj0Var2 = (nj0) ur.a.getObjectVolatile(rc3VarL, j);
            oj0 oj0Var2 = nj0Var2 instanceof oj0 ? (oj0) nj0Var2 : null;
            if (oj0Var2 == null) {
                z = false;
                break;
            }
            rc3VarL = oj0Var2.l();
        }
        this.o = z;
    }

    @Override // defpackage.rc3
    public final boolean O() {
        return this.o;
    }

    @Override // defpackage.rc3
    public final boolean P() {
        return true;
    }

    public final void r0() {
        c0(Unit.a);
    }
}
