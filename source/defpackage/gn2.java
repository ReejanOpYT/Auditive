package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gn2 {
    public final Context a;
    public final String b;
    public final az5 c;
    public final v63 d;
    public final dm e;
    public final rm f;
    public final Looper g;
    public final int h;
    public final g98 i;
    public final ln2 j;

    public gn2(Context context, v63 v63Var, dm dmVar, fn2 fn2Var) {
        fd1.p(context, "Null context is not permitted.");
        fd1.p(v63Var, "Api must not be null.");
        fd1.p(fn2Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        fd1.p(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        String attributionTag = (i < 30 || i < 30) ? null : context.getAttributionTag();
        this.b = attributionTag;
        this.c = i >= 31 ? new az5(context.getAttributionSource()) : null;
        this.d = v63Var;
        this.e = dmVar;
        this.g = fn2Var.b;
        this.f = new rm(v63Var, dmVar, attributionTag);
        ln2 ln2VarD = ln2.d(applicationContext);
        this.j = ln2VarD;
        this.h = ln2VarD.s.getAndIncrement();
        this.i = fn2Var.a;
        lt5 lt5Var = ln2VarD.x;
        lt5Var.sendMessage(lt5Var.obtainMessage(7, this));
    }

    public final dm0 a() {
        dm0 dm0Var = new dm0((byte) 7, false);
        Set set = Collections.EMPTY_SET;
        pr prVar = (pr) dm0Var.m;
        if (prVar == null) {
            prVar = new pr(0);
            dm0Var.m = prVar;
        }
        prVar.addAll(set);
        Context context = this.a;
        dm0Var.o = context.getClass().getName();
        dm0Var.n = context.getPackageName();
        return dm0Var;
    }

    public final fq3 b(n38 n38Var) {
        Looper looper = this.g;
        fd1.p(n38Var, "Listener must not be null");
        fd1.p(looper, "Looper must not be null");
        fq3 fq3Var = new fq3();
        new lt5(looper, (byte) 4);
        fd1.m("castDeviceControllerListenerKey");
        fq3Var.a = new eq3(n38Var);
        return fq3Var;
    }

    public final sc0 c(int i, m27 m27Var) {
        n27 n27Var = new n27();
        ln2 ln2Var = this.j;
        ln2Var.getClass();
        ln2Var.b(n27Var, m27Var.c, this);
        u18 u18Var = new u18(new f28(i, m27Var, n27Var, this.i), ln2Var.t.get(), this);
        lt5 lt5Var = ln2Var.x;
        lt5Var.sendMessage(lt5Var.obtainMessage(4, u18Var));
        return n27Var.a;
    }
}
