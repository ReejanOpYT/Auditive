package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dy0 extends s20 {
    private final lz0 _context;
    private transient cy0<Object> intercepted;

    public dy0(cy0 cy0Var) {
        this(cy0Var, cy0Var != null ? cy0Var.getContext() : null);
    }

    @Override // defpackage.cy0
    public lz0 getContext() {
        lz0 lz0Var = this._context;
        lz0Var.getClass();
        return lz0Var;
    }

    public final cy0<Object> intercepted() {
        cy0<Object> cy0Var = this.intercepted;
        if (cy0Var != null) {
            return cy0Var;
        }
        nz0 nz0Var = (nz0) getContext().T(nn2.s);
        cy0<Object> pg1Var = nz0Var != null ? new pg1(nz0Var, this) : this;
        this.intercepted = pg1Var;
        return pg1Var;
    }

    @Override // defpackage.s20
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        cy0<Object> cy0Var = this.intercepted;
        if (cy0Var != null && cy0Var != this) {
            jz0 jz0VarT = getContext().T(nn2.s);
            jz0VarT.getClass();
            pg1 pg1Var = (pg1) cy0Var;
            do {
                unsafe = ur.a;
                j = pg1.s;
            } while (unsafe.getObjectVolatile(pg1Var, j) == b70.R0);
            Object objectVolatile = unsafe.getObjectVolatile(pg1Var, j);
            me0 me0Var = objectVolatile instanceof me0 ? (me0) objectVolatile : null;
            if (me0Var != null) {
                me0Var.n();
            }
        }
        this.intercepted = bq0.m;
    }

    public dy0(cy0 cy0Var, lz0 lz0Var) {
        super(cy0Var);
        this._context = lz0Var;
    }
}
