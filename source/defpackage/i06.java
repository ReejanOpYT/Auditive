package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class i06 extends dy0 implements s72 {
    public final s72 i;
    public final lz0 m;
    public final int n;
    public lz0 o;
    public cy0 p;

    public i06(s72 s72Var, lz0 lz0Var) {
        super(bq0.n, mt1.i);
        this.i = s72Var;
        this.m = lz0Var;
        this.n = ((Number) lz0Var.C(0, new i05((byte) 9))).intValue();
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        try {
            Object objK = k(cy0Var, obj);
            return objK == vz0.i ? objK : Unit.a;
        } catch (Throwable th) {
            this.o = new gm1(cy0Var.getContext(), th);
            throw th;
        }
    }

    @Override // defpackage.s20, defpackage.wz0
    public final wz0 getCallerFrame() {
        cy0 cy0Var = this.p;
        if (cy0Var instanceof wz0) {
            return (wz0) cy0Var;
        }
        return null;
    }

    @Override // defpackage.dy0, defpackage.cy0
    public final lz0 getContext() {
        lz0 lz0Var = this.o;
        return lz0Var == null ? mt1.i : lz0Var;
    }

    @Override // defpackage.s20
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        Throwable thA = ex5.a(obj);
        if (thA != null) {
            this.o = new gm1(getContext(), thA);
        }
        cy0 cy0Var = this.p;
        if (cy0Var != null) {
            cy0Var.resumeWith(obj);
        }
        return vz0.i;
    }

    public final Object k(cy0 cy0Var, Object obj) {
        lz0 context = cy0Var.getContext();
        be1.S(context);
        lz0 lz0Var = this.o;
        if (lz0Var != context) {
            if (lz0Var instanceof gm1) {
                throw new IllegalStateException(xv6.t("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((gm1) lz0Var).m + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.C(0, new yg4(this, (byte) 7))).intValue() != this.n) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.m + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.o = context;
        }
        this.p = cy0Var;
        ig2 ig2Var = k06.a;
        s72 s72Var = this.i;
        s72Var.getClass();
        Object objInvoke = ig2Var.invoke(s72Var, obj, this);
        if (!ua3.m(objInvoke, vz0.i)) {
            this.p = null;
        }
        return objInvoke;
    }
}
