package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lw2 {
    public static final qt3 a = tt3.b("io.ktor.client.plugins.HttpCallValidator");
    public static final dm0 b = new dm0(fw2.i, new l32((byte) 23), "HttpResponseValidator");
    public static final pw c;

    static {
        nh7 nh7VarD;
        ll0 ll0VarA = dt5.a(Boolean.class);
        try {
            nh7VarD = dt5.d(Boolean.TYPE);
        } catch (Throwable unused) {
            nh7VarD = null;
        }
        c = new pw("ExpectSuccessAttributeKey", new jh7(ll0VarA, nh7VarD));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(List list, Throwable th, jy2 jy2Var, dy0 dy0Var) {
        iw2 iw2Var;
        Iterator it;
        if (dy0Var instanceof iw2) {
            iw2Var = (iw2) dy0Var;
            int i = iw2Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                iw2Var.m = i - Integer.MIN_VALUE;
            } else {
                iw2Var = new iw2(dy0Var);
            }
        } else {
            iw2Var = new iw2(dy0Var);
        }
        Object obj = iw2Var.i;
        int i2 = iw2Var.m;
        if (i2 == 0) {
            mt.R(obj);
            a.h("Processing exception " + th + " for request " + jy2Var.getUrl());
            it = list.iterator();
        } else if (i2 != 1 && i2 != 2) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return;
        } else {
            mt.R(obj);
            it = null;
        }
        if (it.hasNext()) {
            if (it.next() == null) {
                ed0.b();
            } else {
                cr4.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(List list, uy2 uy2Var, dy0 dy0Var) {
        jw2 jw2Var;
        Iterator it;
        int i;
        uy2 uy2Var2;
        if (dy0Var instanceof jw2) {
            jw2Var = (jw2) dy0Var;
            int i2 = jw2Var.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jw2Var.p = i2 - Integer.MIN_VALUE;
            } else {
                jw2Var = new jw2(dy0Var);
            }
        } else {
            jw2Var = new jw2(dy0Var);
        }
        Object obj = jw2Var.o;
        int i3 = jw2Var.p;
        if (i3 == 0) {
            mt.R(obj);
            a.h("Validating response for request " + uy2Var.A().c().getUrl());
            it = list.iterator();
            i = 0;
            uy2Var2 = uy2Var;
        } else {
            if (i3 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = jw2Var.n;
            it = jw2Var.m;
            uy2 uy2Var3 = jw2Var.i;
            mt.R(obj);
            uy2Var2 = uy2Var3;
        }
        while (it.hasNext()) {
            gg2 gg2Var = (gg2) it.next();
            jw2Var.i = uy2Var2;
            jw2Var.m = it;
            jw2Var.n = i;
            jw2Var.p = 1;
            Object objInvoke = gg2Var.invoke(uy2Var2, jw2Var);
            vz0 vz0Var = vz0.i;
            if (objInvoke == vz0Var) {
                return vz0Var;
            }
        }
        return Unit.a;
    }
}
