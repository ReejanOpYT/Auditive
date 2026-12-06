package defpackage;

import android.content.Context;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nv3 {
    private static final dv3 Companion = new dv3();
    public final Context a;
    public final rp5 b;

    public nv3(Context context, uz0 uz0Var) {
        uz0Var.getClass();
        this.a = context;
        d82 d82Var = new d82(ov3.b.a(context, ov3.a[0]).a.getData(), new zb(3, (cy0) null, (byte) 4), (byte) 1);
        iv3 iv3Var = new iv3(d82Var, this, (byte) 0);
        pv3 pv3Var = new pv3();
        i98 i98Var = yk6.a;
        this.b = vf1.M(iv3Var, uz0Var, i98Var, pv3Var);
        vf1.M(new ze1(d82Var, (byte) 4), uz0Var, i98Var, bv3.OFF);
        vf1.M(new iv3(d82Var, this, (byte) 1), uz0Var, i98Var, Float.valueOf(0.0f));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(bv3 bv3Var, dy0 dy0Var) {
        fv3 fv3Var;
        if (dy0Var instanceof fv3) {
            fv3Var = (fv3) dy0Var;
            int i = fv3Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                fv3Var.n = i - Integer.MIN_VALUE;
            } else {
                fv3Var = new fv3(this, dy0Var);
            }
        } else {
            fv3Var = new fv3(this, dy0Var);
        }
        Object obj = fv3Var.i;
        int i2 = fv3Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            ej5 ej5VarA = ov3.b.a(this.a, ov3.a[0]);
            vp vpVar = new vp(bv3Var, cy0Var, (byte) 13);
            fv3Var.n = 1;
            Object objP = ob1.p(ej5VarA, vpVar, fv3Var);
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
