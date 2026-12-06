package defpackage;

import android.database.sqlite.SQLiteDatabase;
import java.lang.reflect.Method;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ey6 implements se7, ap5 {
    public final zx6 a;

    public ey6(zx6 zx6Var) {
        this.a = zx6Var;
    }

    @Override // defpackage.ai5
    public final Object a(String str, sf2 sf2Var, dy0 dy0Var) {
        jy6 jy6VarB0 = this.a.b0(str);
        try {
            Object objInvoke = sf2Var.invoke(jy6VarB0);
            d18.t(jy6VarB0, null);
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                d18.t(jy6VarB0, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.ap5
    public final uz5 b() {
        return this.a;
    }

    @Override // defpackage.se7
    public final Object c(uy6 uy6Var) {
        return Boolean.valueOf(this.a.i.w());
    }

    @Override // defpackage.se7
    public final Object d(re7 re7Var, gg2 gg2Var, uy6 uy6Var) {
        return e(re7Var, gg2Var, uy6Var);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(re7 re7Var, gg2 gg2Var, dy0 dy0Var) throws Throwable {
        dy6 dy6Var;
        ey6 ey6Var;
        ke2 ke2Var;
        if (dy0Var instanceof dy6) {
            dy6Var = (dy6) dy0Var;
            int i = dy6Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                dy6Var.p = i - Integer.MIN_VALUE;
            } else {
                dy6Var = new dy6(this, dy0Var);
            }
        } else {
            dy6Var = new dy6(this, dy0Var);
        }
        Object obj = dy6Var.n;
        int i2 = dy6Var.p;
        if (i2 == 0) {
            mt.R(obj);
            ke2 ke2Var2 = this.a.i;
            ke2Var2.w();
            int iOrdinal = re7Var.ordinal();
            if (iOrdinal == 0) {
                SQLiteDatabase sQLiteDatabase = ke2Var2.i;
                Lazy lazy = ke2.o;
                if (((Method) lazy.getValue()) != null) {
                    Lazy lazy2 = ke2.n;
                    if (((Method) lazy2.getValue()) != null) {
                        Method method = (Method) lazy.getValue();
                        method.getClass();
                        Method method2 = (Method) lazy2.getValue();
                        method2.getClass();
                        Object objInvoke = method2.invoke(sQLiteDatabase, null);
                        if (objInvoke != null) {
                            method.invoke(objInvoke, 0, null, 0, null);
                        } else {
                            ed0.l("Required value was null.");
                        }
                    } else {
                        ke2Var2.c();
                    }
                } else {
                    ke2Var2.c();
                }
            } else if (iOrdinal == 1) {
                ke2Var2.e();
            } else {
                if (iOrdinal != 2) {
                    ed0.b();
                    return null;
                }
                ke2Var2.c();
            }
            try {
                Object ci5Var = new ci5(this, (byte) 1);
                dy6Var.i = this;
                dy6Var.m = ke2Var2;
                dy6Var.p = 1;
                Object objInvoke2 = gg2Var.invoke(ci5Var, dy6Var);
                Object obj2 = vz0.i;
                if (objInvoke2 == obj2) {
                    return obj2;
                }
                ey6Var = this;
                ke2Var = ke2Var2;
                obj = objInvoke2;
            } catch (Throwable th) {
                th = th;
                ey6Var = this;
                ke2Var = ke2Var2;
                ke2Var.j();
                if (!ke2Var.w()) {
                    ey6Var.getClass();
                }
                throw th;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ke2Var = dy6Var.m;
            ey6Var = dy6Var.i;
            try {
                mt.R(obj);
            } catch (Throwable th2) {
                th = th2;
                ke2Var.j();
                if (!ke2Var.w()) {
                    ey6Var.getClass();
                }
                throw th;
            }
        }
        ke2Var.B();
        ke2Var.j();
        if (!ke2Var.w()) {
            ey6Var.getClass();
        }
        return obj;
    }
}
