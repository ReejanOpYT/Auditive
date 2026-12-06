package defpackage;

import android.content.Context;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dl7 {
    public static final dl7 a = new dl7();
    public static final gj5 b = new gj5("usb_exclusive_enabled");

    public static ze1 a(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        return new ze1(new d82(el7.b.a(applicationContext, el7.a[0]).a.getData(), new s93(3, null, (byte) 2), (byte) 1), (byte) 9);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Context context, boolean z, dy0 dy0Var) {
        cl7 cl7Var;
        if (dy0Var instanceof cl7) {
            cl7Var = (cl7) dy0Var;
            int i = cl7Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                cl7Var.n = i - Integer.MIN_VALUE;
            } else {
                cl7Var = new cl7(this, dy0Var);
            }
        } else {
            cl7Var = new cl7(this, dy0Var);
        }
        Object obj = cl7Var.i;
        int i2 = cl7Var.n;
        cy0 cy0Var = null;
        byte b2 = 1;
        if (i2 == 0) {
            mt.R(obj);
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ej5 ej5VarA = el7.b.a(applicationContext, el7.a[0]);
            a87 a87Var = new a87(z, cy0Var, b2);
            cl7Var.n = 1;
            Object objP = ob1.p(ej5VarA, a87Var, cl7Var);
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
