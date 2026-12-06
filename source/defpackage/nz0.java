package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nz0 extends h0 implements jz0 {
    public static final mz0 m = new mz0(nn2.s, new yy0((byte) 1));

    public nz0() {
        super(nn2.s);
    }

    @Override // defpackage.h0, defpackage.lz0
    public final lz0 E(kz0 kz0Var) {
        kz0Var.getClass();
        if (kz0Var instanceof mz0) {
            mz0 mz0Var = (mz0) kz0Var;
            kz0 kz0Var2 = this.i;
            kz0Var2.getClass();
            if ((kz0Var2 != mz0Var && mz0Var.m != kz0Var2) || ((jz0) mz0Var.i.invoke(this)) == null) {
                return this;
            }
        } else if (nn2.s != kz0Var) {
            return this;
        }
        return mt1.i;
    }

    @Override // defpackage.h0, defpackage.lz0
    public final jz0 T(kz0 kz0Var) {
        jz0 jz0Var;
        kz0Var.getClass();
        if (kz0Var instanceof mz0) {
            mz0 mz0Var = (mz0) kz0Var;
            kz0 kz0Var2 = this.i;
            kz0Var2.getClass();
            if ((kz0Var2 == mz0Var || mz0Var.m == kz0Var2) && (jz0Var = (jz0) mz0Var.i.invoke(this)) != null) {
                return jz0Var;
            }
        } else if (nn2.s == kz0Var) {
            return this;
        }
        return null;
    }

    public void e0(lz0 lz0Var, Runnable runnable) {
        e81.o.e0(lz0Var, runnable);
    }

    public void f0(lz0 lz0Var, Runnable runnable) {
        b70.u(this, lz0Var, runnable);
    }

    public boolean g0(lz0 lz0Var) {
        return !(this instanceof ti7);
    }

    public nz0 h0(int i) {
        zc1.g(i);
        return new rn3(this, i);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + f18.t(this);
    }
}
