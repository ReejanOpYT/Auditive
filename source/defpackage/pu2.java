package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pu2 {
    public int a;
    public float b;
    public final Object c;

    public pu2(o67 o67Var) {
        this.c = o67Var;
        this.a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        o67 o67Var = (o67) this.c;
        int i2 = 1;
        if (z) {
            int iE = y81.E(o67Var.f, i, z);
            int lineStart = o67Var.f.getLineStart(iE);
            int iE2 = o67Var.e(iE);
            if (i == lineStart || i == iE2) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.a == i4) {
            return this.b;
        }
        float fI = z3 ? o67Var.i(i, z) : o67Var.j(i, z);
        if (z2) {
            this.a = i4;
            this.b = fI;
        }
        return fI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f, dy0 dy0Var) {
        ju5 ju5Var;
        if (dy0Var instanceof ju5) {
            ju5Var = (ju5) dy0Var;
            int i = ju5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ju5Var.n = i - Integer.MIN_VALUE;
            } else {
                ju5Var = new ju5(this, dy0Var);
            }
        } else {
            ju5Var = new ju5(this, dy0Var);
        }
        Object objInvoke = ju5Var.i;
        int i2 = ju5Var.n;
        if (i2 == 0) {
            mt.R(objInvoke);
            ps0 ps0Var = (ps0) this.c;
            Float f2 = new Float(f);
            ju5Var.n = 1;
            objInvoke = ps0Var.invoke(f2, ju5Var);
            vz0 vz0Var = vz0.i;
            if (objInvoke == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objInvoke);
        }
        this.b += ((Number) objInvoke).floatValue();
        return Unit.a;
    }

    public pu2(int i, ps0 ps0Var) {
        this.a = i;
        this.c = ps0Var;
    }
}
