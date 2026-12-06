package defpackage;

import android.content.Context;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x93 {
    public static final x93 a = new x93();
    public static final gj5 b = new gj5("internal_direct_enabled");
    public static final gj5 c = new gj5("force_software_volume");

    public static ze1 a(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        return new ze1(new d82(((ej5) y93.a(applicationContext)).a.getData(), new s93(3, null, (byte) 0), (byte) 1), (byte) 2);
    }

    public static ze1 b(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        byte b2 = 3;
        return new ze1(new d82(((ej5) y93.a(applicationContext)).a.getData(), new s93(b2, null, (byte) 1), (byte) 1), b2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Context context, boolean z, dy0 dy0Var) {
        v93 v93Var;
        if (dy0Var instanceof v93) {
            v93Var = (v93) dy0Var;
            int i = v93Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                v93Var.n = i - Integer.MIN_VALUE;
            } else {
                v93Var = new v93(this, dy0Var);
            }
        } else {
            v93Var = new v93(this, dy0Var);
        }
        Object obj = v93Var.i;
        int i2 = v93Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            z31 z31VarA = y93.a(applicationContext);
            we1 we1Var = new we1(z, cy0Var, (byte) 3);
            v93Var.n = 1;
            Object objP = ob1.p(z31VarA, we1Var, v93Var);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Context context, boolean z, dy0 dy0Var) {
        w93 w93Var;
        if (dy0Var instanceof w93) {
            w93Var = (w93) dy0Var;
            int i = w93Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                w93Var.n = i - Integer.MIN_VALUE;
            } else {
                w93Var = new w93(this, dy0Var);
            }
        } else {
            w93Var = new w93(this, dy0Var);
        }
        Object obj = w93Var.i;
        int i2 = w93Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            z31 z31VarA = y93.a(applicationContext);
            we1 we1Var = new we1(z, cy0Var, (byte) 4);
            w93Var.n = 1;
            Object objP = ob1.p(z31VarA, we1Var, w93Var);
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
